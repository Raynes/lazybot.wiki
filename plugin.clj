(ns sexpbot.plugins.hello
  (:use sexpbot.registry))

(defplugin
  (:cmd
   "Say hello!"
   #{"sayhi"}
   (fn [{:keys [nick] :as com-m}]
     (send-message com-m (str nick ": Hello!")))))