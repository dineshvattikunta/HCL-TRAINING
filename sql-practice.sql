-- SQL Practice Problem: Food Delivery Database (MySQL)

CREATE DATABASE IF NOT EXISTS food_del_db;
USE food_del_db;

-- 1. Customers table
CREATE TABLE customers (
    customer_id   INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone         VARCHAR(15) NOT NULL,
    city          VARCHAR(50) NOT NULL
);

-- 2. Restaurants table
CREATE TABLE restaurants (
    restaurant_id   INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_name VARCHAR(100) NOT NULL,
    city            VARCHAR(50) NOT NULL
);

-- 3. Menu items table (belongs to a restaurant)
CREATE TABLE menu_items (
    item_id       INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id INT NOT NULL,
    item_name     VARCHAR(100) NOT NULL,
    price         DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_menuitems_restaurant
        FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

-- 4. Orders table (links customer and restaurant)
CREATE TABLE orders (
    order_id      INT AUTO_INCREMENT PRIMARY KEY,
    customer_id   INT NOT NULL,
    restaurant_id INT NOT NULL,
    order_date    DATE NOT NULL,
    status        VARCHAR(30) NOT NULL,
    total_amount  DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_orders_customer
        FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT fk_orders_restaurant
        FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

-- 5. Order items junction table (many-to-many between orders and menu_items)
CREATE TABLE order_items (
    order_id INT NOT NULL,
    item_id  INT NOT NULL,
    quantity INT NOT NULL,
    PRIMARY KEY (order_id, item_id),
    CONSTRAINT fk_orderitems_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id),
    CONSTRAINT fk_orderitems_item
        FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

-- 6. Payments table (one-to-one with orders via UNIQUE order_id)
CREATE TABLE payments (
    payment_id     INT AUTO_INCREMENT PRIMARY KEY,
    order_id       INT NOT NULL UNIQUE,
    payment_method VARCHAR(40) NOT NULL,
    payment_status VARCHAR(40) NOT NULL,
    amount         DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_payments_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- Sample data inserts
INSERT INTO customers (customer_name, phone, city) VALUES
    ('Aarav Mehta', '9876543210', 'Hyderabad'),
    ('Diya Nair', '9123456780', 'Bangalore'),
    ('Rohan Verma', '9988776655', 'Hyderabad');

INSERT INTO restaurants (restaurant_name, city) VALUES
    ('Spice Kitchen', 'Hyderabad'),
    ('Pizza Hub', 'Bangalore');

INSERT INTO menu_items (restaurant_id, item_name, price) VALUES
    (1, 'Chicken Biryani', 280.00),
    (1, 'Paneer Tikka', 220.00),
    (2, 'Margherita Pizza', 350.00),
    (2, 'Garlic Bread', 140.00);

INSERT INTO orders (customer_id, restaurant_id, order_date, status, total_amount) VALUES
    (1, 1, '2026-12-10', 'DELIVERED', 500.00),
    (2, 2, '2026-12-12', 'PREPARING', 490.00),
    (3, 1, '2026-12-14', 'DELIVERED', 280.00);

INSERT INTO order_items (order_id, item_id, quantity) VALUES
    (1, 1, 1),
    (1, 2, 1),
    (2, 3, 1),
    (2, 4, 1),
    (3, 1, 1);

INSERT INTO payments (order_id, payment_method, payment_status, amount) VALUES
    (1, 'UPI', 'PAID', 500.00),
    (2, 'CARD', 'PENDING', 490.00),
    (3, 'CASH', 'PAID', 280.00);

-- Practice queries

-- 1. Find customers in Hyderabad
SELECT customer_name, phone
FROM customers
WHERE city = 'Hyderabad';

-- 2. Find menu items priced between 200 and 350
SELECT item_name, price
FROM menu_items
WHERE price BETWEEN 200.00 AND 350.00;

-- 3. Find items matching a keyword with LIKE
SELECT item_name, price
FROM menu_items
WHERE item_name LIKE '%Pizza%' OR item_name LIKE '%Biryani%';

-- 4. Find orders with status IN ('DELIVERED', 'PREPARING')
SELECT order_id, order_date, status, total_amount
FROM orders
WHERE status IN ('DELIVERED', 'PREPARING');

-- 5. Update order status
UPDATE orders
SET status = 'DELIVERED'
WHERE order_id = 2;

-- 6. Show customer name, restaurant name, order status, and payment method
SELECT c.customer_name, r.restaurant_name, o.status, p.payment_method, o.total_amount
FROM orders o
JOIN customers c ON o.customer_id = c.customer_id
JOIN restaurants r ON o.restaurant_id = r.restaurant_id
JOIN payments p ON o.order_id = p.order_id;
