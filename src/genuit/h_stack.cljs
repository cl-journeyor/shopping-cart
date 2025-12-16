(ns genuit.h-stack
  (:require [jnors-reagent.core :as jr]
            [reagent.core :as r]))

(r/defc h-stack
  [& props]
  (let [props-map (jr/props-map props)
        children (jr/props-children props)]
    [:div.h-stack props-map
     children]))
