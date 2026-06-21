(ns url-shortener.cli
  (:require [url-shortener.client :as client]
            [clojure.string :as str]))

(defn- prompt [msg]
  (println msg)
  (print "  > ") (flush)
  (read-line))

(defn display-menu []
  (println "\n=== URL SHORTENER ===")
  (println "1. Сократить ссылку\n2. Найти оригинал\n3. Изменить ссылку\n4. Удалить ссылку\n5. Выйти")
  (print "Выбери действие: ") (flush))

(defn run-cli []
  (loop []
    (display-menu)
    (let [choice (read-line)]
      (cond
        (= choice "1") (do (println (client/create-short (prompt "Введите ссылку для сокращения:"))) (recur))
        (= choice "2") (do (println (client/show-long (prompt "Введите короткий код:"))) (recur))
        
        (= choice "3") 
        (let [input (prompt "Введите код и новую ссылку через пробел:")
              parts (str/split input #"\s+" 2)]
          (if (= (count parts) 2)
            (println (client/update-url (first parts) (second parts)))
            (println "Ошибка: неверный формат."))
          (recur))

        (= choice "4") (do (println (client/delete-url (prompt "Введите код для удаления:"))) (recur))
        (= choice "5") (println "Работа завершена.")
        :else (do (println "Неверный выбор.") (recur))))))