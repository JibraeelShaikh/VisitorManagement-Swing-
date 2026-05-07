CREATE DATABASE visitor_db;
USE visitor_db;

CREATE TABLE visitors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    timestamp DATETIME,
    name VARCHAR(100),
    phone VARCHAR(15),
    purpose VARCHAR(255)
);