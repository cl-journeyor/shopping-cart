(ns genuit.h-fraction
  (:require [clojure.string :as str]
            [jnors-reagent.core :as jr]
            [reagent.core :as r]))

(r/defc h-fraction
  [& props]
  (let [props-map (jr/props-map props)
        children (jr/props-children props)
        updated-map (assoc-in
                     props-map
                     [:style :grid-template-columns]
                     (->> (repeat (count children) "1fr") (str/join " ")))]
    [:div.h-fraction updated-map
     children]))
