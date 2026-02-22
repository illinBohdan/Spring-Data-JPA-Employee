
ТЕХСТЕК
---------

Spring Boot
https://spring.io/projects/spring-boot

Spring Data JPA
https://spring.io/projects/spring-data-jpa

H2 Database
https://www.h2database.com/html/main.html

Lombok
https://projectlombok.org/


JAVA ПРОЕКТ
-------------

(1) Переходимо до Spring Initializr
https://start.spring.io/

(2) Конфігурація проекту
(цифрові позначення версій можуть
змінюватись з розвитком фреймворку):
  (a) Project: Maven
  (b) Spring Boot: обираємо стабільну версію
  (c) Project Metadata:
    Group: залишаємо так
    Artifact: Spring-Boot-Data-Jpa-H2
    Name: залишаємо так
    Description: залишаємо так
    Packaging name: залишаємо так
    Packaging: War
	Configuration: Properties
    Java: 21
  (d) Dependencies:
    Spring Boot DevTools
	Lombok
    Spring Web
    Spring Data JPA
    H2 Database

(3) Перевіряємо. Клікаємо GENERATE.

(4) Зформований zip-файл розпакуємо
в папці наших проектів.

(5) Відкриваємо проект в IDE.
Досліджуємо
	src/main/
    pom.xml

(6) В src/main формуємо та структуруємо
необхідний контент.


ТЕСТУВАННЯ ПРОГРАМИ
---------------------

В IDE запустити

com.example.Spring_Boot_Data_Jpa_H2.SpringBootDataJpaH2Application

У консолі IDE, серед іншої інформації, має з'явитися

...: H2 console available at '/h2-console'. Database available at 'jdbc:h2:mem:test_db'

test_db – база даних для тестування програми. Вона знаходиться в режимі пам'яті.

Щоб перевірити функціональність бази даних, запустіть у веб-браузері

localhost:8080/h2-console

З'явиться сторінка входу в консоль H2 DB. На сторінці є:

JDBC URL: jdbc:h2:mem:test_db
User Name: root
Password: (порожнє поле)

Натисніть кнопку Connect. Має з'явитися консоль H2 DB.
У цій консолі вже є таблиця USERS.

Клацніть на таблицю USERS. У розділі SQL-запитів має з'явитися

SELECT * FROM USERS

Натисніть Run. Під розділом SQL-запитів з'явиться таблиця USERS.
Наразі вона порожня.

Дані таблиці будуть змінюватися після кожного виконаного REST-запиту.
Ви можете перевірити це, через SQL-запит SELECT.

Далі, тестуємо програму через виконання REST-запитів.


РЕСУРСИ
----------

https://spring.io/projects/spring-data-jpa
https://www.baeldung.com/the-persistence-layer-with-spring-data-jpa
https://www.baeldung.com/spring-data-repositories
https://www.baeldung.com/spring-data-jpa-update-or-insert
https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/http/ResponseEntity.html
https://www.baeldung.com/spring-response-entity
https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
https://www.marcobehler.com/guides/spring-transaction-management-transactional-in-depth
https://www.baeldung.com/transaction-configuration-with-jpa-and-spring

