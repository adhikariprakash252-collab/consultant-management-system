-- ========================================
-- Consultant Management System
-- Database: consultant_db
-- ========================================

-- Create Database
CREATE DATABASE IF NOT EXISTS consultant_db;
USE consultant_db;

-- Create Consultants Table
CREATE TABLE IF NOT EXISTS consultants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    technology VARCHAR(50) NOT NULL,
    experience INT NOT NULL,
    created_at BIGINT NOT NULL,
    updated_at BIGINT,
    INDEX idx_name (name),
    INDEX idx_technology (technology),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert Sample Data
INSERT INTO consultants (name, email, phone, technology, experience, created_at, updated_at) VALUES
('John Doe', 'john.doe@example.com', '+1-234-567-8900', 'Java', 5, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000),
('Jane Smith', 'jane.smith@example.com', '+1-987-654-3210', 'Python', 7, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000),
('Mike Johnson', 'mike.johnson@example.com', '+1-555-123-4567', 'JavaScript', 4, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000),
('Sarah Williams', 'sarah.williams@example.com', '+1-333-456-7890', 'React', 6, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000),
('Robert Brown', 'robert.brown@example.com', '+1-777-888-9999', 'Spring Boot', 8, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000),
('Emily Davis', 'emily.davis@example.com', '+1-666-555-4444', 'SQL', 3, UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000);

-- Verify Data
SELECT COUNT(*) as total_consultants FROM consultants;
