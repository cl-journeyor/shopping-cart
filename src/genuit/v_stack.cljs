(ns genuit.v-stack
  (:require [jnors-reagent.core :as jr]
            [reagent.core :as r]))

(r/defc v-stack
  [& props]
  (let [props-map (jr/props-map props)
        children (jr/props-children props)]
    [:div.v-stack props-map
     children]))
