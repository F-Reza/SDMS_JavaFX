-- Database: `sdms_db`

-- --------------------------------------------------------
-- Users Table
-- --------------------------------------------------------
CREATE TABLE `users` (
  `user_id` INT(11) NOT NULL AUTO_INCREMENT,
  `user_name` VARCHAR(50) NOT NULL,
  `display_name` VARCHAR(255) NOT NULL,
  `password` VARCHAR(255) NOT NULL,
  `user_type` ENUM('owner','client') NOT NULL DEFAULT 'client',
  `status` ENUM('Active','Inactive') NOT NULL DEFAULT 'Active',
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------
-- Clients Table
-- --------------------------------------------------------
CREATE TABLE `clients` (
  `client_id` INT(11) NOT NULL,
  `first_name` VARCHAR(50) NOT NULL,
  `last_name` VARCHAR(50) NOT NULL,
  `firm_name` VARCHAR(300) NOT NULL,
  `email` VARCHAR(200) NOT NULL,
  `phone` VARCHAR(14) NOT NULL,
  `address` VARCHAR(350) NOT NULL,
  `mou_req` VARCHAR(20) NOT NULL,
  PRIMARY KEY (`client_id`),
  CONSTRAINT `fk_client_user` FOREIGN KEY (`client_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------
-- Stocks Table
-- --------------------------------------------------------
CREATE TABLE `stocks` (
  `stock_id` INT(11) NOT NULL AUTO_INCREMENT,
  `steel_type` VARCHAR(50) NOT NULL,
  `grade` VARCHAR(50) NOT NULL,
  `tonnes_available` DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (`stock_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------
-- Orders Table
-- --------------------------------------------------------
CREATE TABLE `orders` (
  `order_id` INT(11) NOT NULL AUTO_INCREMENT,
  `client_id` INT(11) NOT NULL,
  `steel_type` VARCHAR(50) NOT NULL,
  `grade` VARCHAR(50) NOT NULL,
  `width` DECIMAL(10,2) NOT NULL,
  `length` DECIMAL(10,2) NOT NULL,
  `order_date` DATE NOT NULL,
  `order_status` ENUM('Placed','In Production','Quality Check','Dispatched','Delivered', 'Cancelled') NOT NULL DEFAULT 'Placed',
  PRIMARY KEY (`order_id`),
  CONSTRAINT `fk_order_client` FOREIGN KEY (`client_id`) REFERENCES `clients` (`client_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;