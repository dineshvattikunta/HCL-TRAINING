-- CRUD Operations (Read): SELECT with WHERE, AND, OR, NOT, and ORDER BY

CREATE TABLE learners (
    id     INT PRIMARY KEY,
    name   VARCHAR(100),
    city   VARCHAR(50),
    score  INT,
    active INT -- 1 = active, 0 = inactive
);

INSERT INTO learners VALUES
    (1, 'Aarav', 'Hyderabad', 88, 1),
    (2, 'Diya', 'Bangalore', 95, 1),
    (3, 'Vikram', 'Chennai', 64, 0),
    (4, 'Sneha', 'Hyderabad', 76, 1),
    (5, 'Rohan', 'Pune', 91, 0);

-- Select specific columns only
SELECT name, score FROM learners;

-- WHERE with comparison operators (=, >, <=)
SELECT name, city, score
FROM learners
WHERE score >= 80;

-- Combining conditions with AND / OR
SELECT name, city, score
FROM learners
WHERE city = 'Hyderabad' AND active = 1;

SELECT name, city
FROM learners
WHERE city = 'Bangalore' OR city = 'Pune';

-- Using NOT to exclude rows
SELECT name, city
FROM learners
WHERE NOT city = 'Chennai';

-- Sorting results with ORDER BY (ASC or DESC)
SELECT name, score
FROM learners
WHERE active = 1
ORDER BY score DESC;
