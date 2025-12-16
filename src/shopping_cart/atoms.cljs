(ns shopping-cart.atoms
  (:require [reagent.core :as r]))

(def cart-items (r/atom []))

(def total (r/atom 0))
