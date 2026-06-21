(ns url-shortener.db
  (:require [clojure.java.jdbc :as jdbc]))

(def db {:classname "org.sqlite.JDBC" :subprotocol "sqlite" :subname "url_shortener.db"})

(defn init-db []
  (jdbc/execute! db ["CREATE TABLE IF NOT EXISTS urls (short TEXT PRIMARY KEY, original TEXT)"]))

(defn insert-url [short original] (jdbc/insert! db :urls {:short short :original original}) short)
(defn get-url [short] (:original (first (jdbc/query db ["SELECT original FROM urls WHERE short = ?" short]))))
(defn update-url [short url] (jdbc/update! db :urls {:original url} ["short = ?" short]))
(defn delete-url [short] (jdbc/delete! db :urls ["short = ?" short]))