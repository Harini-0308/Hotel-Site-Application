CREATE DATABASE IF NOT EXISTS hotel_db;
USE hotel_db;

CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Insert a default admin user (password: admin123)
INSERT INTO employees (username, password, role) VALUES ('admin', 'admin123', 'Admin') 
ON DUPLICATE KEY UPDATE username='admin';

CREATE TABLE IF NOT EXISTS rooms (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    room_type VARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'Available'
);

INSERT INTO rooms (room_number, room_type, price, status) VALUES 
('101', 'Single', 100.00, 'Available'),
('102', 'Double', 150.00, 'Available'),
('201', 'Suite', 300.00, 'Available')
ON DUPLICATE KEY UPDATE room_number=VALUES(room_number);
CREATE TABLE IF NOT EXISTS customers ( id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100), phone VARCHAR(20), address TEXT );
