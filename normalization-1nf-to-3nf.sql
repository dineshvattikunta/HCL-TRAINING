-- Database Normalization: 1NF, 2NF, and 3NF explained with table examples

-- Why normalize? To remove duplicate data and prevent insert/update/delete bugs.

-- UNNORMALIZED EXAMPLE (Bad design):
-- student_id | name  | subjects         | dept_name | dept_building
-- 1          | Rahul | Java, SQL        | CSE       | Block A
-- Problems: multiple values in 'subjects', repeating department building info.

-- 1NF (First Normal Form):
-- Rule: Every column holds a single atomic value (no comma-separated lists), plus a Primary Key.
CREATE TABLE students_1nf (
    student_id INT,
    name       VARCHAR(100),
    subject    VARCHAR(50),
    PRIMARY KEY (student_id, subject)
);

INSERT INTO students_1nf VALUES (1, 'Rahul', 'Java'), (1, 'Rahul', 'SQL');

-- 2NF (Second Normal Form):
-- Rule: Must be in 1NF, and every non-key column must depend on the WHOLE primary key (no partial dependency).
-- Split student details from enrolled subjects so 'name' doesn't depend only on student_id.
CREATE TABLE students_2nf (
    student_id INT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL
);

CREATE TABLE student_subjects_2nf (
    student_id INT,
    subject    VARCHAR(50),
    PRIMARY KEY (student_id, subject),
    FOREIGN KEY (student_id) REFERENCES students_2nf(student_id)
);

-- 3NF (Third Normal Form):
-- Rule: Must be in 2NF, and non-key columns must NOT depend on another non-key column (no transitive dependency).
-- Move dept_building to its own table instead of storing it inside employees/students.
CREATE TABLE departments_3nf (
    dept_id       INT PRIMARY KEY,
    dept_name     VARCHAR(50) NOT NULL,
    dept_building VARCHAR(50) NOT NULL
);

CREATE TABLE students_3nf (
    student_id INT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    dept_id    INT NOT NULL,
    FOREIGN KEY (dept_id) REFERENCES departments_3nf(dept_id)
);

INSERT INTO departments_3nf VALUES (10, 'CSE', 'Block A');
INSERT INTO students_3nf VALUES (1, 'Rahul', 10);

SELECT s.student_id, s.name, d.dept_name, d.dept_building
FROM students_3nf s
JOIN departments_3nf d ON s.dept_id = d.dept_id;
