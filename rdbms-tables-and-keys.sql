-- Relational Database Concepts: Tables, Keys, Constraints, and When to Use RDBMS

-- When to use RDBMS (MySQL, PostgreSQL, Oracle):
-- 1. Data has clear rows, columns, and relationships (users, orders, payments)
-- 2. You need strict ACID transactions and data consistency (banking, inventory)
-- 3. You need complex filtering and JOIN queries

-- Creating a table with Primary Key and common constraints
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,              -- Unique identifier for each row
    full_name   VARCHAR(100) NOT NULL,        -- Cannot be left empty
    email       VARCHAR(100) UNIQUE NOT NULL, -- Must be unique across all rows
    age         INT CHECK (age >= 18),        -- Rule: age must be 18 or older
    status      VARCHAR(20) DEFAULT 'ACTIVE'  -- Default value if not provided
);

-- Creating a second table linked with a Foreign Key
CREATE TABLE orders (
    order_id    INT PRIMARY KEY,
    customer_id INT NOT NULL,
    amount      DECIMAL(10, 2) NOT NULL CHECK (amount > 0),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- Inserting sample valid rows
INSERT INTO customers (customer_id, full_name, email, age)
VALUES (1, 'Rahul Sharma', 'rahul@mail.com', 24);

INSERT INTO orders (order_id, customer_id, amount)
VALUES (1001, 1, 1499.50);

SELECT * FROM customers;
SELECT * FROM orders;
