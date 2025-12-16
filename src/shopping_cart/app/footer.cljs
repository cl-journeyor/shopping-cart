(ns shopping-cart.app.footer
  (:require [genuit.h-stack :refer [h-stack]]
            [reagent.core :as r]))

(r/defc footer
  []
  [h-stack {:class "footer"}
   "(C)opyright - All rights reserved"])
