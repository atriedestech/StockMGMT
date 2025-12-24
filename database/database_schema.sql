-- Stock Management Database Schema
-- Database: batch7to8

CREATE DATABASE IF NOT EXISTS batch7to8;
USE batch7to8;

-- Product Table
CREATE TABLE IF NOT EXISTS product (
    pid INT PRIMARY KEY AUTO_INCREMENT,
    pname VARCHAR(100) NOT NULL,
    purprice INT NOT NULL,
    salprice INT NOT NULL
);

-- Customer Table  
CREATE TABLE IF NOT EXISTS customer (
    cid INT PRIMARY KEY AUTO_INCREMENT,
    cname VARCHAR(100) NOT NULL,
    cadd VARCHAR(255),
    mob BIGINT,
    type INT NOT NULL COMMENT '1=Supplier, 2=Customer'
);

-- Purchase Table
CREATE TABLE IF NOT EXISTS purchase (
    purid INT PRIMARY KEY AUTO_INCREMENT,
    invno VARCHAR (50) NOT NULL UNIQUE,
    custid INT NOT NULL,
    prodid INT NOT NULL,
    qty INT NOT NULL,
    tamount INT NOT NULL,
    FOREIGN KEY (custid) REFERENCES customer(cid),
    FOREIGN KEY (prodid) REFERENCES product(pid)
);

-- Stock Table
CREATE TABLE IF NOT EXISTS stock (
    sid INT PRIMARY KEY AUTO_INCREMENT,
    prodid INT NOT NULL UNIQUE,
    qty INT NOT NULL DEFAULT 0,
    FOREIGN KEY (prodid) REFERENCES product(pid)
);

-- Insert sample data for testing
INSERT INTO customer (cname, cadd, mob, type) VALUES 
('ABC Suppliers', 'Delhi', 9876543210, 1),
('XYZ Suppliers', 'Mumbai', 9876543211, 1);

INSERT INTO product (pname, purprice, salprice) VALUES 
('Laptop', 50000, 60000),
('Mouse', 200, 300);

INSERT INTO stock (prodid, qty) VALUES 
(1, 0),
(2, 0);
