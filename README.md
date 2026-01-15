# 🎓 Student Performance Management System

A real-life backend application built using **Spring Boot** to manage and analyze student academic performance.  
This project follows **industry best practices** and is suitable for **Java Backend / Spring Boot fresher roles**.

---

## 🚀 Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- REST APIs
- Maven
- Lombok

---

## 🏗️ Architecture

Clean layered architecture for scalability and maintainability.

---

## ✨ Features

### Student Management
- Add new student
- Fetch students by:
  - Gender
  - Course
  - Marks
  - Name

### Business Logic
- Automatic result calculation:
  - **DISTINCTION** → Marks ≥ 75
  - **PASS** → Marks ≥ 40
  - **FAIL** → Marks < 40

### Reports
- Gender-wise student report
- Course-wise student report
- Top performers report
- Passed students report
- Failed students report

### Best Practices
- Constructor-based Dependency Injection
- Global Exception Handling
- DTO usage
- Case-insensitive search
- Clean REST API design

---

## 🗄️ Database Details
- **Database Name:** `student_db`
- **Table Name:** `students`

| id | name | gender | marks | course | status |
|----|------|--------|-------|--------|--------|

---

## 🔌 REST API Endpoints



---

## ▶️ How to Run
1. Clone repository  
   `git clone https://github.com/Durfnkn/SpringBoot-StudentRegistration.git`

2. Create database  
   `CREATE DATABASE student_db;`

3. Update DB credentials in `application.properties`

4. Run project  
   `mvn spring-boot:run`

5. Open browser  
   `http://localhost:9090`

---

## 👨‍💻 Author
**Saurabh Pal**  
Java Backend Developer | Spring Boot  

⭐ Star the repository if you find it useful!
