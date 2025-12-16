(ns shopping-cart.utils)

(defn number->mxn
  [x]
  (-> (js/Intl.NumberFormat.
       "es-MX"
       (js-obj "style" "currency" "currency" "MXN"))
      (.format x)))
