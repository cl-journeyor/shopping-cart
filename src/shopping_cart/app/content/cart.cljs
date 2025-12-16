(ns shopping-cart.app.content.cart
  (:require [genuit.button :refer [button]]
            [genuit.table :refer [table]]
            [jnors.core :as jnor]
            [phosphor.icons :as icons]
            [reagent.core :as r]
            [shopping-cart.atoms :as ats]
            [shopping-cart.utils :as u]))

(r/defc cart
  []
  (letfn [(remove-from-cart
            [{item-id :id}]
            (let [cart-entry (jnor/find-first
                              #(= (:id %) item-id)
                              @ats/cart-items)]
              (swap!
               ats/cart-items
               (fn [cis]
                 (if (= (:quantity cart-entry) 1)
                   (filterv #(not= (:id %) item-id) cis) ; Remove entry.
                   (mapv ; Update existing entry.
                    (fn [ci]
                      (if (= (:id ci) item-id)
                        (-> ci
                            (update :quantity dec)
                            (update :amount #(- % (:price ci))))
                        ci))
                    cis))))
              (swap! ats/total #(- % (:price cart-entry)))))
          (process-cart-items
            [rels]
            (for [rel rels]
              (-> rel
                  (assoc
                   ""
                   [button {:class "remove-button"
                            :on-click (fn [] (remove-from-cart rel))}
                    (-> (icons/icon :phosphor.bold/minus)
                        (icons/render {:width "1em"}))])
                  (dissoc :id)
                  (update :price u/number->mxn)
                  (update :amount u/number->mxn))))]
    (if (empty? @ats/cart-items)
      [:div "Your cart is empty"]
      [:<>
       [:div (str "Cart: " (u/number->mxn @ats/total))]
       [table {:classes {:labels "table-cell"
                         :cells "table-cell"}
               :rels (process-cart-items @ats/cart-items)}]])))
