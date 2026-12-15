-- CRUD Operations (Update & Delete): UPDATE and DELETE with WHERE

CREATE TABLE staff (
    staff_id INT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    role     VARCHAR(50) NOT NULL,
    salary   DECIMAL(10, 2) NOT NULL
);

INSERT INTO staff VALUES
    (1, 'Amit', 'Developer', 60000),
    (2, 'Priya', 'Tester', 45000),
    (3, 'Kiran', 'Intern', 20000),
    (4, 'Neha', 'Manager', 85000);

-- UPDATE single column for a specific row
-- Always include WHERE so you don't accidentally update every row!
UPDATE staff
SET salary = 50000
WHERE staff_id = 2;

-- UPDATE multiple columns at once
UPDATE staff
SET role = 'Junior Developer', salary = 35000
WHERE name = 'Kiran';

-- DELETE specific row using WHERE
DELETE FROM staff
WHERE staff_id = 3;

-- Check remaining rows after updates and delete
SELECT * FROM staff;
