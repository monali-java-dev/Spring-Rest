# Spring REST API

## 📌 Project Overview

This project demonstrates the fundamentals of **Spring Boot REST API** development.

It includes REST endpoints that return different types of responses such as String, JSON Objects, Lists, and demonstrates the use of **Path Variables**, **Request Parameters**, and **Global Exception Handling**.

---

## 🚀 Features

* REST API using Spring Boot
* GET APIs
* JSON Response
* Java Object Response
* List Response
* Path Variable
* Request Parameter
* Global Exception Handling
* Custom Exception

---

## 📂 Project Structure

```text
src
 └── main
      ├── java
      │     └── com.aadiandjava
      │            ├── RestController.java
      │            ├── Student.java
      │            ├── StudentNotFoundException.java
      │            ├── AppException.java
      │            └── SpringRestApplication.java
      │
      └── resources
            └── application.properties
```

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Web
* REST API
* Maven
* Eclipse IDE
* Postman
* Git
* GitHub

---

## 📌 REST APIs

| HTTP Method | Endpoint            | Description                            |
| ----------- | ------------------- | -------------------------------------- |
| GET         | /welcome            | Welcome Message                        |
| GET         | /greet              | Greeting Message                       |
| GET         | /user               | Returns Map Response                   |
| GET         | /student            | Returns Single Student                 |
| GET         | /students           | Returns List of Students               |
| GET         | /students/{id}      | Search Student using Path Variable     |
| GET         | /javastudents?sid=1 | Search Student using Request Parameter |

---

## 📚 Concepts Covered

* REST Architecture
* JSON Response
* Java Collections
* @RestController
* @GetMapping
* @PathVariable
* @RequestParam
* Exception Handling
* Custom Exception
* Response Handling

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Run the Spring Boot application.
5. Open Postman or Browser.
6. Test the REST APIs.

---

## 📸 Sample API

```http
GET /welcome
```

Response

```text
Welcome I am Using Spring Rest APIS
```

---

## 👩‍💻 Author

**Monali Babasaheb Palve**
