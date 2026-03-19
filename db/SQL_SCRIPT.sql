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

-- Insert realistic data for RESTAURANT
INSERT INTO RESTAURANT (restaurant_id, name, cuisine, location, Price_range) VALUES
('R001', 'Antonio''s', 'Fine Dining', 'Tagaytay City', '$$$$'),
('R002', 'Mendokoro Ramenba', 'Japanese', 'Makati City', '$$$'),
('R003', 'Manam Comfort Filipino', 'Filipino', 'BGC, Taguig', '$$'),
('R004', 'Wildflour Cafe + Bakery', 'Cafe/Bakery', 'Salcedo Village, Makati', '$$$'),
('R005', 'Jollibee', 'Fast Food', 'Quezon City', '$');

-- Insert realistic data for USER
INSERT INTO USER (user_id, user_type, name, username, email, creation_date) VALUES
('U001', 'Admin', 'Juan Dela Cruz', 'juandc', 'juan.delacruz@example.com', '2023-01-15'),
('U002', 'Regular', 'Maria Clara', 'mariac', 'maria.clara@example.com', '2023-02-20'),
('U003', 'Regular', 'Jose Rizal', 'joser', 'jose.rizal@example.com', '2023-03-10'),
('U004', 'Critic', 'Andres Bonifacio', 'andresb', 'andres.bonifacio@example.com', '2023-04-05'),
('U005', 'Regular', 'Emilio Aguinaldo', 'emilioa', 'emilio.aguinaldo@example.com', '2023-05-12');

-- Insert realistic data for USER_FAVORITE
INSERT INTO USER_FAVORITE (user_id, restaurant_id) VALUES
('U001', 'R001'),
('U001', 'R002'),
('U002', 'R003'),
('U003', 'R002'),
('U004', 'R004');
