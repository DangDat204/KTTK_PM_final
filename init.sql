-- Initialize database
CREATE DATABASE IF NOT EXISTS lprms_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create user if not exists (root is already created by MYSQL_ROOT_PASSWORD)
-- The MYSQL_USER and MYSQL_PASSWORD env vars will create the user automatically

-- Grant privileges
GRANT ALL PRIVILEGES ON lprms_db.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON lprms_db.* TO 'lprms_user'@'%';
FLUSH PRIVILEGES;
