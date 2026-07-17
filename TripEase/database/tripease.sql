-- ==========================================
-- TripEase Bus Booking System Database
-- ==========================================

DROP DATABASE IF EXISTS tripease;

CREATE DATABASE tripease;

USE tripease;

-- ==========================================
-- USERS TABLE
-- ==========================================

CREATE TABLE users (

                       user_id INT AUTO_INCREMENT PRIMARY KEY,

                       name VARCHAR(100) NOT NULL,

                       email VARCHAR(100) UNIQUE NOT NULL,

                       password VARCHAR(100) NOT NULL

);

-- ==========================================
-- BUSES TABLE
-- ==========================================

CREATE TABLE buses (

                       bus_id INT AUTO_INCREMENT PRIMARY KEY,

                       bus_name VARCHAR(100) NOT NULL,

                       source VARCHAR(50) NOT NULL,

                       destination VARCHAR(50) NOT NULL,

                       departure_time TIME NOT NULL,

                       price INT NOT NULL

);

-- ==========================================
-- BOOKINGS TABLE
-- ==========================================

CREATE TABLE bookings (

                          booking_id INT AUTO_INCREMENT PRIMARY KEY,

                          user_id INT NOT NULL,

                          bus_id INT NOT NULL,

                          booking_date DATE DEFAULT (CURRENT_DATE),

                          FOREIGN KEY (user_id)
                              REFERENCES users(user_id)
                              ON DELETE CASCADE,

                          FOREIGN KEY (bus_id)
                              REFERENCES buses(bus_id)
                              ON DELETE CASCADE

);

-- ==========================================
-- SAMPLE USERS
-- ==========================================

INSERT INTO users(name,email,password)

VALUES

    ('Khushi','khushi@gmail.com','12345'),

    ('Rahul','rahul@gmail.com','12345'),

    ('Priya','priya@gmail.com','12345');

-- ==========================================
-- SAMPLE BUSES
-- ==========================================

INSERT INTO buses
(bus_name,source,destination,departure_time,price)

VALUES

    ('Express Travels',
     'Delhi',
     'Bangalore',
     '10:00:00',
     1500),

    ('Royal Bus',
     'Ranchi',
     'Kolkata',
     '20:30:00',
     900),

    ('Green Line',
     'Bhubaneswar',
     'Hyderabad',
     '06:00:00',
     1200),

    ('Volvo Luxury',
     'Patna',
     'Ranchi',
     '09:30:00',
     700),

    ('Night Rider',
     'Mumbai',
     'Pune',
     '22:15:00',
     600);

-- ==========================================
-- SAMPLE BOOKINGS
-- ==========================================

INSERT INTO bookings
(user_id,bus_id,booking_date)

VALUES

    (1,1,'2026-07-17'),

    (2,2,'2026-07-18'),

    (3,4,'2026-07-20');

-- ==========================================
-- CHECK DATA
-- ==========================================

SELECT * FROM users;
SELECT * FROM buses;
SELECT * FROM bookings;