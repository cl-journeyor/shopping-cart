(ns shopping-cart.app.content.available-items
  (:require [genuit.button :refer [button]]
            [genuit.table :refer [table]]
            [jnors.core :as jnor]
            [phosphor.icons :as icons]
            [reagent.core :as r]
            [shopping-cart.atoms :as ats]
            [shopping-cart.utils :as u]))

(r/defc available-items
  []
  (let [items (r/atom nil)
        add-to-cart (fn [item]
                      (let [item-from-cart (jnor/find-first
                                            #(= (:id %) (:id item))
                                            @ats/cart-items)]
                        (swap!
                         ats/cart-items
                         (fn [cis]
                           (if item-from-cart
                             (mapv ; Update existing entry.
                              (fn [ci]
                                (if (= (:id ci) (:id item))
                                  (-> ci
                                      (update :quantity inc)
                                      (update :amount #(+ % (:price ci))))
                                  ci))
                              cis)
                             (conj ; Add a new entry.
                              cis
                              (-> item
                                  (assoc :quantity 1)
                                  (assoc :amount (:price item)))))))
                        (swap! ats/total #(+ % (:price item)))))
        process-items (fn [rels]
                        (for [rel rels]
                          (-> rel
                              (assoc
                               ""
                               [button {:class "add-button"
                                        :on-click (fn []
                                                    (add-to-cart rel))}
                                (-> (icons/icon :phosphor.bold/plus)
                                    (icons/render {:width "1em"}))])
                              (dissoc :id)
                              (update :price u/number->mxn))))
        fetch-items (fn []
                      (-> (js/fetch "data/items.json")
                          (.then #(.json %))
                          (.then #(swap!
                                   items
                                   (fn [_]
                                     (-> %
                                         (js->clj :keywordize-keys true)
                                         (process-items)))))))]
    (fetch-items)
    (fn []
      (if @items
        [:<>
         [:div "Limited deals"]
         [table {:classes {:labels "table-cell"
                           :cells "table-cell"}
                 :rels @items}]]
        [:div "Loading..."]))))
