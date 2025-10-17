# 📚 Library Management System (Java + MySQL)

A console-based Library Management System implemented in Java using MySQL for data storage.  
It uses the DAO pattern to manage **Books**, **Students**, and **Issued Books**.

## Features

- Add/View Books
- Register/View Students
- Issue/Return Books
- View Issued Books
- Uses MySQL database to persist data

## Technologies

- Java (JDK 17+ recommended)
- MySQL
- JDBC (via MySQL Connector/J)

## Database Setup

1. Create database:
```sql
CREATE DATABASE IF NOT EXISTS librarydb;
USE librarydb;
