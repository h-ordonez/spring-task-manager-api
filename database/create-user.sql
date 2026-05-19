-- Drop user first if they exist
DROP USER IF EXISTS YOUR_USERNAME@'localhost';

-- Create user with appropriate privileges
CREATE USER YOUR_USERNAME @'localhost' IDENTIFIED BY YOUR_USER_PW;

GRANT ALL PRIVILEGES ON *.* TO YOUR_USERNAME@'localhost';