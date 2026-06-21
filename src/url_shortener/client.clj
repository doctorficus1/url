(ns url-shortener.client
  (:require [clj-http.client :as http]))

(def server-url "http://localhost:8080")

(defn- request [method path opts]
  (let [res (http/request (merge {:method method :url (str server-url path) :throw-exceptions false} opts))]
    (if (= (:status res) 200) (:body res) nil)))

(defn create-short [url]
  (if-let [code (request :post "" {:query-params {:url url}})]
    (str "Ответ: " code)
    "Ответ: Ошибка"))

(defn show-long [short]
  (if-let [long-url (request :get (str "/" short) {})]
    (str "Ответ: " long-url)
    "Ответ: Ошибка"))

(defn update-url [short new-url]
  (if (request :put (str "/" short) {:query-params {:url new-url}})
    "Ответ: OK"
    "Ответ: Ошибка"))

(defn delete-url [short]
  (if (request :delete (str "/" short) {})
    "Ответ: OK"
    "Ответ: Ошибка"))