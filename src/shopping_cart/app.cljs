(ns shopping-cart.app
  (:require [genuit.v-stack :refer [v-stack]]
            [reagent.core :as r]
            [shopping-cart.app.content :refer [content]]
            [shopping-cart.app.footer :refer [footer]]
            [shopping-cart.app.header :refer [header]]))

(r/defc app
  []
  [v-stack {:class "app"}
   [header]
   [content]
   [footer]])
