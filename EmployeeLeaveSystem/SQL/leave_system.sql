-- SQL: create database and tables for Employee Leave Management System
CREATE DATABASE IF NOT EXISTS leave_system;
USE leave_system;

CREATE TABLE IF NOT EXISTS Employee (
    emp_id INT PRIMARY KEY,
    name VARCHAR(50),
    password VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS LeaveRequest (
    leave_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    leave_type VARCHAR(20),
    status VARCHAR(20) DEFAULT 'PENDING',
    applied_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES Employee(emp_id)
);

INSERT INTO Employee (emp_id, name, password) VALUES (101, 'Pragna', '1234');
INSERT INTO Employee (emp_id, name, password) VALUES (102, 'Ramesh', 'abcd');
