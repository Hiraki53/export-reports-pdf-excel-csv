-- ==========================================
-- Version: V1__init_database.sql
-- Description: Initial database setup (PostgreSQL Compatible)
-- ==========================================

-- 1. Create Users Table
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Create Categories Table
CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT
);

-- 3. Create Products Table
CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    category_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
);

-- 4. Create Employees Table (Fixed for PostgreSQL)
CREATE TABLE employee (
    assemble_level INT DEFAULT NULL,
    cobol_level INT DEFAULT NULL,
    experience_yrs INT DEFAULT NULL,
    java_level INT DEFAULT NULL,
    python_level INT DEFAULT NULL,
    department VARCHAR(255) DEFAULT NULL,
    employee_id VARCHAR(255) NOT NULL,
    employee_name VARCHAR(255) DEFAULT NULL,
    position VARCHAR(255) DEFAULT NULL,
    project VARCHAR(255) DEFAULT NULL,
    PRIMARY KEY (employee_id)
);

-- 5. Seed Data
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Gadgets, devices, and accessories'),
('Books', 'Fiction, non-fiction, and textbooks');

INSERT INTO users (username, email, password_hash) VALUES 
('admin', 'admin@example.com', 'super_secure_hash_here');