# 📚 RESTful Bookstore API

A backend REST API built using Spring Boot and MySQL to manage Books and Authors.  
This project demonstrates full CRUD operations, database integration, and API documentation using Swagger.

---

## 🚀 Features

- Create, Read, Update, Delete (CRUD) for Authors
- Create, Read, Update, Delete (CRUD) for Books
- Many-to-One relationship (Book → Author)
- MySQL database integration
- Swagger (OpenAPI) documentation
- RESTful API architecture

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot 3.5.10
- Spring Data JPA
- MySQL
- Maven
- Swagger (springdoc-openapi)
- Eclipse IDE

---

## 🗄️ Database Configuration

Make sure MySQL is running and create database:


CREATE DATABASE bookstore_db;
## Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
---

### ▶️ How to Run the Project

- Clone the repository:

git clone https://github.com/SaiTharunM/restful-bookstore-api.git


- Open in Eclipse or IntelliJ.

Run:

- BookstoreApiApplication.java


- Server starts at:

http://localhost:8080

---
## 📖 API Documentation

Swagger UI available at:

http://localhost:8080/swagger-ui.html

## 📌 API Endpoints
👤 Author APIs

GET /api/authors
GET /api/authors/{id}
POST /api/authors
PUT /api/authors/{id}
DELETE /api/authors/{id}

## 📚 Book APIs

GET /api/books
GET /api/books/{id}
POST /api/books
PUT /api/books/{id}
DELETE /api/books/{id}

## 🧠 Learning Outcomes

Understanding REST architecture
Working with Spring Boot & JPA
Managing database relationships
API testing using Swagger & Postman
Version control using Git & GitHub

## 👨‍💻 Author

Sai Tharun M
B.Tech - Computer Science & Engineering
GitHub: https://github.com/SaiTharunM

⭐ If you found this project useful, feel free to star the repository!


---

