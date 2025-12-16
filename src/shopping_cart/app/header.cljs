(ns shopping-cart.app.header
  (:require [genuit.h-stack :refer [h-stack]]
            [reagent.core :as r]))

(r/defc header
  []
  [h-stack {:class "header"}
   [:img {:src "images/icon.png"
          :alt "App icon"}]])
