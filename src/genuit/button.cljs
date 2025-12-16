(ns genuit.button
  (:require [jnors-reagent.core :as jr]
            [reagent.core :as r]))

(r/defc button
  [& props]
  (let [props-map (jr/props-map props)
        children (jr/props-children props)]
    [:button.button (assoc props-map :type "button")
     children]))
