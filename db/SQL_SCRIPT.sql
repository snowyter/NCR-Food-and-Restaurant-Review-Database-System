DROP DATABASE IF EXISTS ccinfom_s19_04;
CREATE DATABASE ccinfom_s19_04;
USE ccinfom_s19_04;

CREATE TABLE RESTAURANT (
    restaurant_id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    cuisine VARCHAR(100),
    location VARCHAR(255),
    Price_range VARCHAR(50)
);

CREATE TABLE USER (
    user_id VARCHAR(50) PRIMARY KEY,
    user_type VARCHAR(50),
    name VARCHAR(255) NOT NULL,
    username VARCHAR(100) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    creation_date DATE
);

CREATE TABLE USER_FAVORITE (
    user_id VARCHAR(50),
    restaurant_id VARCHAR(50),
    PRIMARY KEY (user_id, restaurant_id),
    FOREIGN KEY (user_id) REFERENCES USER(user_id) ON DELETE CASCADE,
    FOREIGN KEY (restaurant_id) REFERENCES RESTAURANT(restaurant_id) ON DELETE CASCADE
);

CREATE TABLE DISH_TYPE (
    type_id VARCHAR(50) PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL
);

CREATE TABLE DISH (
    dish_id VARCHAR(50) PRIMARY KEY,
    restaurant_id VARCHAR(50) NOT NULL,
    type_id VARCHAR(50) NOT NULL,
    dish_name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    preparation_time VARCHAR(50),
    is_vegan BOOLEAN DEFAULT FALSE,
    is_vegetarian BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (restaurant_id) REFERENCES RESTAURANT(restaurant_id) ON DELETE CASCADE,
    FOREIGN KEY (type_id) REFERENCES DISH_TYPE(type_id) ON DELETE CASCADE
);

CREATE TABLE REVIEW_TRANSACTION (
    review_id VARCHAR(50) PRIMARY KEY,
    user_id VARCHAR(50) NOT NULL,
    restaurant_id VARCHAR(50) NOT NULL,
    staff_rating INT CHECK (staff_rating >= 1 AND staff_rating <= 5),
    food_rating INT CHECK (food_rating >= 1 AND food_rating <= 5),
    review_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES USER(user_id) ON DELETE CASCADE,
    FOREIGN KEY (restaurant_id) REFERENCES RESTAURANT(restaurant_id) ON DELETE CASCADE
);

INSERT INTO RESTAURANT (restaurant_id, name, cuisine, location, Price_range) VALUES
('R001', 'Antonios', 'Fine Dining', 'Tagaytay City', '$$$$'),
('R002', 'Mendokoro Ramenba', 'Japanese', 'Makati City', '$$$'),
('R003', 'Manam Comfort Filipino', 'Filipino', 'BGC, Taguig', '$$'),
('R004', 'Wildflour Cafe + Bakery', 'Cafe/Bakery', 'Salcedo Village, Makati', '$$$'),
('R005', 'Jollibee', 'Fast Food', 'Quezon City', '$');

INSERT INTO USER (user_id, user_type, name, username, email, creation_date) VALUES
('U001', 'Admin', 'Juan Dela Cruz', 'juandc', 'juan.delacruz@example.com', '2023-01-15'),
('U002', 'Regular', 'Maria Clara', 'mariac', 'maria.clara@example.com', '2023-02-20'),
('U003', 'Regular', 'Jose Rizal', 'joser', 'jose.rizal@example.com', '2023-03-10'),
('U004', 'Critic', 'Andres Bonifacio', 'andresb', 'andres.bonifacio@example.com', '2023-04-05'),
('U005', 'Regular', 'Emilio Aguinaldo', 'emilioa', 'emilio.aguinaldo@example.com', '2023-05-12');

INSERT INTO USER_FAVORITE (user_id, restaurant_id) VALUES
('U001', 'R001'),
('U001', 'R002'),
('U002', 'R003'),
('U003', 'R002'),
('U004', 'R004');

INSERT INTO DISH_TYPE (type_id, type_name) VALUES
('DT001', 'Appetizers'),
('DT002', 'Main Course'),
('DT003', 'Desserts'),
('DT004', 'Beverages'),
('DT005', 'Sides');

INSERT INTO DISH (dish_id, restaurant_id, type_id, dish_name, price, preparation_time, is_vegan, is_vegetarian) VALUES
('D001', 'R001', 'DT002', 'Wagyu Steak', 2500.00, '20 mins', 0, 0),
('D002', 'R002', 'DT002', 'Tonkotsu Ramen', 450.00, '15 mins', 0, 0),
('D003', 'R003', 'DT002', 'Adobo', 180.00, '25 mins', 0, 0),
('D004', 'R004', 'DT001', 'Croissant', 120.00, '5 mins', 0, 1),
('D005', 'R005', 'DT002', 'Fried Chicken', 99.00, '10 mins', 0, 0);

INSERT INTO REVIEW_TRANSACTION (review_id, user_id, restaurant_id, staff_rating, food_rating, review_date) VALUES
('REV001', 'U001', 'R001', 5, 5, '2026-03-20 14:30:00'),
('REV002', 'U002', 'R003', 4, 5, '2026-03-21 12:00:00'),
('REV003', 'U003', 'R002', 5, 4, '2026-03-22 19:45:00'),
('REV004', 'U004', 'R004', 4, 4, '2026-03-23 10:15:00');
