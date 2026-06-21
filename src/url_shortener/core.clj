(ns url-shortener.core
  (:require [url-shortener.db :as db]
            [url-shortener.server :as server]
            [url-shortener.cli :as cli])
  (:gen-class))

(defn -main [& args]
  (db/init-db)
  (if (seq args)
    (let [port (Integer/parseInt (first args))]
      (server/start-server port))
    (cli/run-cli)))