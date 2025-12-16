(ns shopping-cart.core
  (:require [reagent.dom :as d]
            [shopping-cart.app :refer [app]]))

(defn mount-root []
  (d/render [app] (.getElementById js/document "app")))

(defn ^:export init! []
  (mount-root))
