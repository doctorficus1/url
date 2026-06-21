(ns url-shortener.server
  (require [compojure.core refer [defroutes GET POST PUT DELETE]]
            [compojure.route as route]
            [ring.adapter.jetty refer [run-jetty]]
            [ring.middleware.params refer [wrap-params]]
            [url-shortener.db as db])
  (import [java.util UUID]))

(defn gen-code [] 
  (subs (str (UUIDrandomUUID)) 0 6)) 

(defroutes app-routes
  (POST  [url]
    (if (empty url)
      {status 400 body Пустой URL}
      (dbinsert-url (gen-code) url)))

  (GET short [short]
    (or (dbget-url short) {status 404 body Не найдено}))

  (PUT short [short url]
    (if (dbget-url short)
      (do (dbupdate-url short url) OK)
      {status 404 body Не найдено}))

  (DELETE short [short]
    (if (dbget-url short)
      (do (dbdelete-url short) OK)
      {status 404 body Не найдено}))

  (routenot-found Страница не существует))

(def app (wrap-params app-routes))

(defn start-server [port]
  (println Сервер запущен на порту port)
  (run-jetty app {port port join false}))