-- Database Relationships: One-to-One, One-to-Many, and Many-to-Many

-- 1. One-to-One (1:1): One user has one profile
CREATE TABLE users (
    user_id  INT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE user_profiles (
    profile_id INT PRIMARY KEY,
    user_id    INT UNIQUE NOT NULL, -- UNIQUE enforces 1:1 relationship
    phone      VARCHAR(20),
    city       VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 2. One-to-Many (1:N): One department has many employees
CREATE TABLE departments (
    dept_id   INT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL
);

CREATE TABLE employees (
    emp_id   INT PRIMARY KEY,
    emp_name VARCHAR(100) NOT NULL,
    dept_id  INT NOT NULL,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- 3. Many-to-Many (M:N): Students enroll in many courses, courses have many students
-- Solved using a middle (junction) table
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    title     VARCHAR(100) NOT NULL
);

CREATE TABLE enrollments (
    student_id INT,
    course_id  INT,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

-- Sample data
INSERT INTO users VALUES (1, 'dinesh');
INSERT INTO user_profiles VALUES (10, 1, '9876543210', 'Hyderabad');

INSERT INTO departments VALUES (1, 'Engineering');
INSERT INTO employees VALUES (101, 'Ananya', 1), (102, 'Vikram', 1);

INSERT INTO students VALUES (1, 'Aarav'), (2, 'Diya');
INSERT INTO courses VALUES (501, 'Core Java'), (502, 'SQL Basics');
INSERT INTO enrollments VALUES (1, 501), (1, 502), (2, 501);

-- Querying Many-to-Many relationship with JOIN
SELECT s.name AS student_name, c.title AS course_title
FROM enrollments e
JOIN students s ON e.student_id = s.student_id
JOIN courses c  ON e.course_id = c.course_id;
