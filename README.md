# Job Application Management System — Backend

A SpringBoot REST API that powers the **Job Application Management System**, handling business logic, search functionality, and database operations.

👉 **Frontend Repository:**
[https://github.com/Soumadeep1221/Job-Application_Frontend](https://github.com/Soumadeep1221/Job-Application_Frontend)

---

## 🚀 Overview

This backend service provides RESTful endpoints to:

* Retrieve job postings
* Create new jobs
* Update listings
* Delete jobs
* Search by title, description

Built using layered architecture to promote clean code and scalability.

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Web MVC**
* **Spring Data JPA**
* **Lombok**
* **Maven**
* **Embedded Apache Tomcat**
* **PostgreSQL**

---

## 🧱 Architecture

Controller → Service → Repository → Database

This structure ensures:

* Maintainable code
* Clear separation of concerns
* Scalability
* Easier debugging and testing

---

## 💡 IDE Recommendation

For the best development experience, it is recommended to run this project using:

✅ **IntelliJ IDEA**
✅ **Eclipse**

These IDEs provide excellent support for:

* Maven dependency management
* Spring Boot projects
* Java development

While other editors can be used, dedicated Java IDEs make setup significantly easier.

---

## ⚠️ Important Configuration Note

Before running the application:

👉 Open `application.properties`

You may find pre-configured database credentials (username and password).

**Replace them with your own PostgreSQL credentials before starting the project.**

Failing to update these values may result in:

* Connection errors
* Unintended database operations

Always use your own database for local development.

---

## ⚙️ Running the Project

### Steps

1. Clone the repository:

```bash
git clone https://github.com/Soumadeep1221/Job-Application_Backend
```

2. Open the project in **IntelliJ IDEA** or **Eclipse**.

3. Update database credentials in `application.properties`.

4. Run the Spring Boot application — dependencies are already configured via Maven.

Server runs on:

```
http://localhost:8080
```

---

## 📌 Project Evolution

This project is a major upgrade from an earlier implementation that featured:

* JSP-based frontend
* No dedicated database

### Enhancements

✅ Integrated PostgreSQL
✅ Designed REST APIs for client applications
✅ Enabled persistent storage
✅ Transitioned toward modern full-stack architecture

The backend is now capable of supporting scalable frontend applications such as React.

---

## 🔗 Client Application

This API is consumed by the React frontend.

👉 Frontend Repo:
[https://github.com/Soumadeep1221/Job-Application_Frontend](https://github.com/Soumadeep1221/Job-Application_Frontend)

Run both services together for the complete system.

---

## 🎯 Ideal For

* Learning Spring Boot REST architecture
* Understanding JPA with PostgreSQL
* Building production-style APIs
