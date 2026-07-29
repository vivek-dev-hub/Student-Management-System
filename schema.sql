-- ============================================
-- Student Management System - Database Schema
-- ============================================
-- Run this in MySQL Workbench or terminal:
--   mysql -u root -p < schema.sql
-- ============================================

CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    roll_number VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(15),
    date_of_birth DATE,
    gender VARCHAR(10) NOT NULL DEFAULT 'MALE',
    address VARCHAR(255),
    course VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    enrollment_year INT NOT NULL,
    gpa DECIMAL(3,2) DEFAULT 0.00,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Sample Data
INSERT INTO students (roll_number, first_name, last_name, email, phone, date_of_birth, gender, address, course, department, enrollment_year, gpa, status) VALUES
('STU001', 'John', 'Smith', 'john.smith@university.edu', '555-0101', '2002-03-15', 'MALE', '123 Main St, New York', 'B.Tech', 'Computer Science', 2023, 3.85, 'ACTIVE'),
('STU002', 'Sarah', 'Johnson', 'sarah.j@university.edu', '555-0102', '2001-07-22', 'FEMALE', '456 Oak Ave, Boston', 'B.Tech', 'Information Technology', 2022, 3.92, 'ACTIVE'),
('STU003', 'Mike', 'Williams', 'mike.w@university.edu', '555-0103', '2002-11-10', 'MALE', '789 Pine Rd, Chicago', 'B.Sc', 'Mathematics', 2023, 3.45, 'ACTIVE'),
('STU004', 'Emily', 'Brown', 'emily.b@university.edu', '555-0104', '2001-05-30', 'FEMALE', '321 Elm St, Seattle', 'B.Com', 'Business Admin', 2022, 3.78, 'GRADUATED'),
('STU005', 'David', 'Davis', 'david.d@university.edu', '555-0105', '2003-01-18', 'MALE', '654 Maple Dr, Austin', 'B.Tech', 'Electronics', 2024, 3.67, 'ACTIVE'),
('STU006', 'Lisa', 'Miller', 'lisa.m@university.edu', '555-0106', '2002-09-25', 'FEMALE', '987 Cedar Ln, Denver', 'B.Tech', 'Computer Science', 2023, 3.55, 'ACTIVE'),
('STU007', 'James', 'Wilson', 'james.w@university.edu', '555-0107', '2001-12-03', 'MALE', '147 Birch Way, Miami', 'M.Sc', 'Physics', 2022, 3.33, 'INACTIVE'),
('STU008', 'Emma', 'Moore', 'emma.m@university.edu', '555-0108', '2003-04-12', 'FEMALE', '258 Walnut St, Dallas', 'B.Tech', 'Mechanical', 2024, 3.88, 'ACTIVE'),
('STU009', 'Alex', 'Taylor', 'alex.t@university.edu', '555-0109', '2002-08-08', 'OTHER', '369 Spruce Ave, Portland', 'B.Sc', 'Chemistry', 2023, 3.21, 'SUSPENDED'),
('STU010', 'Olivia', 'Anderson', 'olivia.a@university.edu', '555-0110', '2001-06-17', 'FEMALE', '741 Ash Blvd, Phoenix', 'B.Tech', 'Computer Science', 2022, 3.95, 'ACTIVE');

SELECT * FROM students;
