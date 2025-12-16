(ns shopping-cart.app.content
  (:require [genuit.h-fraction :refer [h-fraction]]
            [genuit.v-stack :refer [v-stack]]
            [reagent.core :as r]
            [shopping-cart.app.content.available-items :refer [available-items]]
            [shopping-cart.app.content.cart :refer [cart]]))

(r/defc content
  []
  [h-fraction {:class "content"}
   [v-stack {:class "table-container"}
    [available-items]]
   [v-stack {:class "table-container"}
    [cart]]])
