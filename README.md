# Employee Management System (JDBC + PostgreSQL)

## 📌 Description
A Java console-based application that performs CRUD operations 
on Employee records using JDBC and PostgreSQL.

## 🛠 Technologies Used
- Java
- JDBC
- PostgreSQL
- SQL

## 🚀 Features
- Insert Employee
- View All Employees
- View Employee By ID
- Update Employee
- Delete Employee

## 🗄 Database Setup

CREATE TABLE employee (
    empid INT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    salary DOUBLE PRECISION,
    age INT
);

## ▶ How to Run
1. Configure database credentials in GetConnection.java
2. Run EmployeeController.java
3. Use menu options

---

Developed by Navin