(ns genuit.table
  (:require [clojure.string :as str]
            [reagent.core :as r]))

(r/defc table
  [{rels :rels
    {:keys [self labels cells]} :classes}]
  (if (empty? rels)
    [:table]
    (let [col-names (->> rels
                         first
                         keys
                         (map #(-> %
                                   name
                                   (str/replace \- \space)
                                   str/capitalize)))]
      [:table.table {:class self}
       [:thead
        [:tr
         (for [col-name col-names]
           [:th {:key col-name
                 :class labels}
            col-name])]]
       [:tbody
        (map-indexed
         (fn [i rel]
           [:tr {:key i}
            (for [[k v] rel]
              [:td {:key k
                    :class cells}
               v])])
         rels)]])))
