-- CRUD Operations (Create & Insert): CREATE TABLE and INSERT INTO

-- Create a table for storing products
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    category   VARCHAR(50) NOT NULL,
    price      DECIMAL(10, 2) NOT NULL,
    stock      INT NOT NULL
);

-- Insert a single row specifying column names
INSERT INTO products (product_id, name, category, price, stock)
VALUES (1, 'Wireless Mouse', 'Accessories', 25.50, 40);

-- Insert multiple rows in one statement
INSERT INTO products (product_id, name, category, price, stock)
VALUES
    (2, 'Mechanical Keyboard', 'Accessories', 79.99, 25),
    (3, 'Laptop Stand', 'Office', 35.00, 15),
    (4, '27-Inch Monitor', 'Display', 299.00, 10),
    (5, 'USB-C Cable', 'Accessories', 12.00, 100);

-- Verify all inserted rows
SELECT * FROM products;
