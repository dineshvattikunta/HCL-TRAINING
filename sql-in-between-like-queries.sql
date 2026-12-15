-- CRUD Operations (Pattern & Range Filters): IN, NOT IN, BETWEEN, and LIKE

CREATE TABLE catalog (
    id       INT PRIMARY KEY,
    item     VARCHAR(100),
    brand    VARCHAR(50),
    price    DECIMAL(10, 2)
);

INSERT INTO catalog VALUES
    (1, 'Java Programming Book', 'OReilly', 45.00),
    (2, 'Spring Boot Guide', 'Manning', 55.00),
    (3, 'Gaming Laptop', 'Dell', 1200.00),
    (4, 'Office Monitor', 'LG', 280.00),
    (5, 'JavaScript Basics', 'OReilly', 35.00),
    (6, 'Mechanical Pen', 'Parker', 15.00);

-- IN: match any value from a list (cleaner than multiple OR conditions)
SELECT item, brand, price
FROM catalog
WHERE brand IN ('OReilly', 'Manning');

-- NOT IN: exclude values in a list
SELECT item, brand
FROM catalog
WHERE brand NOT IN ('Dell', 'LG');

-- BETWEEN: inclusive range check (works for numbers and dates)
SELECT item, price
FROM catalog
WHERE price BETWEEN 30.00 AND 100.00;

-- LIKE with '%' (matches zero or more characters)
-- Items starting with 'Java'
SELECT item, price
FROM catalog
WHERE item LIKE 'Java%';

-- Items containing 'Guide' anywhere
SELECT item, price
FROM catalog
WHERE item LIKE '%Guide%';

-- LIKE with '_' (matches exactly one character)
-- Brand with exactly 2 letters (e.g., 'LG')
SELECT item, brand
FROM catalog
WHERE brand LIKE '__';
