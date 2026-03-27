-- Create Database
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'SearchDB')
BEGIN
    CREATE DATABASE SearchDB;
END
GO

USE SearchDB;
GO

-- Drop existing table and procedure if they exist
IF EXISTS (SELECT * FROM sys.procedures WHERE name = 'sp_SearchProducts')
    DROP PROCEDURE sp_SearchProducts;
GO

IF OBJECT_ID('Products', 'U') IS NOT NULL
    DROP TABLE Products;
GO

-- Create Products table
CREATE TABLE Products (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(1000),
    price DECIMAL(10, 2) NOT NULL,
    category NVARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
GO

-- Create Stored Procedure for searching
CREATE PROCEDURE sp_SearchProducts
    @keyword NVARCHAR(255)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT * FROM Products
    WHERE name LIKE '%' + @keyword + '%'
       OR description LIKE '%' + @keyword + '%'
       OR category LIKE '%' + @keyword + '%'
    ORDER BY name ASC;
END;
GO

-- Insert sample data
INSERT INTO Products (name, description, price, category) VALUES
('Laptop Pro', 'High-performance laptop with 16GB RAM', 1299.99, 'Electronics'),
('Wireless Mouse', 'Ergonomic wireless mouse for productivity', 29.99, 'Electronics'),
('USB-C Cable', 'Fast charging USB-C cable 2m', 12.99, 'Accessories'),
('Monitor Stand', 'Adjustable aluminum monitor stand', 49.99, 'Office'),
('Mechanical Keyboard', 'RGB mechanical gaming keyboard', 89.99, 'Electronics'),
('Laptop Bag', 'Water-resistant laptop backpack', 59.99, 'Accessories'),
('External SSD', '1TB portable solid state drive', 129.99, 'Storage'),
('Screen Protector', 'Anti-glare screen protector pack', 19.99, 'Accessories'),
('Webcam HD', '1080p HD webcam for streaming', 79.99, 'Electronics'),
('Desk Lamp', 'LED desk lamp with USB charging', 39.99, 'Office');
GO

-- Verify data
SELECT * FROM Products;
GO
