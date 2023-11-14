-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema enjoytrip
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema enjoytrip
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `enjoytrip` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci ;
USE `enjoytrip` ;

-- -----------------------------------------------------
-- Table `enjoytrip`.`members`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`members` (
    `user_id` VARCHAR(16) NOT NULL,
    `user_name` VARCHAR(20) NOT NULL,
    `user_password` VARCHAR(80) NOT NULL,
    `email_id` VARCHAR(20) NULL DEFAULT NULL,
    `email_domain` VARCHAR(45) NULL DEFAULT NULL,
    `join_date` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `is_admin` TINYINT(1) NOT NULL DEFAULT '0',
    PRIMARY KEY (`user_id`),
    UNIQUE KEY (`email_id`, `email_domain`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`board`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`board` (
                                                   `article_no` INT NOT NULL AUTO_INCREMENT,
                                                   `user_id` VARCHAR(16) NULL DEFAULT NULL,
    `subject` VARCHAR(100) NULL DEFAULT NULL,
    `content` VARCHAR(2000) NULL DEFAULT NULL,
    `hit` INT NULL DEFAULT '0',
    `register_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`article_no`),
    INDEX `board_to_members_user_id_fk` (`user_id` ASC) VISIBLE,
    CONSTRAINT `board_to_members_user_id_fk`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`file_info`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`file_info` (
                                                       `file_info_id` INT NOT NULL,
                                                       `save_folder` VARCHAR(45) NOT NULL,
    `original_file` VARCHAR(50) NOT NULL,
    `save_file` VARCHAR(50) NOT NULL,
    PRIMARY KEY (`file_info_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`file_manager`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`file_manager` (
                                                          `file_manager_id` INT NOT NULL,
                                                          `reference_id` INT NOT NULL,
                                                          `reference_type` VARCHAR(50) NOT NULL,
    `file_info_id` INT NOT NULL,
    PRIMARY KEY (`file_manager_id`),
    INDEX `file_info_id` (`file_info_id` ASC) VISIBLE,
    CONSTRAINT `file_manager_ibfk_1`
    FOREIGN KEY (`file_info_id`)
    REFERENCES `enjoytrip`.`file_info` (`file_info_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`hot_place`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`hot_place` (
                                                       `hot_place_id` INT NOT NULL,
                                                       `location` VARCHAR(50) NOT NULL,
    `latitude` DECIMAL(11,7) NOT NULL,
    `longitude` DECIMAL(11,7) NOT NULL,
    `visit_time` TIMESTAMP NULL DEFAULT NULL,
    `place_type` VARCHAR(50) NOT NULL,
    `content` TEXT NULL DEFAULT NULL,
    `user_id` VARCHAR(16) NOT NULL,
    PRIMARY KEY (`hot_place_id`),
    INDEX `user_id` (`user_id` ASC) VISIBLE,
    CONSTRAINT `hot_place_ibfk_1`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`newsinfo`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`newsinfo` (
                                                      `news_info_id` INT NOT NULL AUTO_INCREMENT,
                                                      `title` VARCHAR(100) NOT NULL,
    `originallink` VARCHAR(255) NULL DEFAULT NULL,
    `link` VARCHAR(255) NOT NULL,
    `description` VARCHAR(255) NULL DEFAULT NULL,
    `pub_date` VARCHAR(100) NULL DEFAULT NULL,
    PRIMARY KEY (`news_info_id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 11
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_plan`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_plan` (
                                                       `trip_plan_id` INT NOT NULL,
                                                       `represent_latitude` DECIMAL(11,7) NOT NULL,
    `represent_longitude` DECIMAL(11,7) NOT NULL,
    `plan_title` VARCHAR(50) NOT NULL,
    `content` TEXT NULL DEFAULT NULL,
    `represent_location` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`trip_plan_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_detail`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_detail` (
                                                         `trip_detail_id` INT NOT NULL,
                                                         `trip_order` INT NOT NULL,
                                                         `latitude` DECIMAL(11,7) NOT NULL,
    `longitude` DECIMAL(11,7) NOT NULL,
    `location` VARCHAR(50) NOT NULL,
    `trip_plan_id` INT NOT NULL,
    PRIMARY KEY (`trip_detail_id`),
    INDEX `trip_plan_id` (`trip_plan_id` ASC) VISIBLE,
    CONSTRAINT `trip_detail_ibfk_1`
    FOREIGN KEY (`trip_plan_id`)
    REFERENCES `enjoytrip`.`trip_plan` (`trip_plan_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_member`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_member` (
                                                         `trip_plan_id` INT NOT NULL,
                                                         `user_id` VARCHAR(16) NOT NULL,
    PRIMARY KEY (`trip_plan_id`, `user_id`),
    INDEX `user_id` (`user_id` ASC) VISIBLE,
    CONSTRAINT `trip_member_ibfk_1`
    FOREIGN KEY (`trip_plan_id`)
    REFERENCES `enjoytrip`.`trip_plan` (`trip_plan_id`),
    CONSTRAINT `trip_member_ibfk_2`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
