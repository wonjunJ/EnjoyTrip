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
    `is_notice` TINYINT(1) NOT NULL DEFAULT '0',
    `likes` INT NOT NULL DEFAULT '0',
    PRIMARY KEY (`article_no`),
    INDEX `board_to_members_user_id_fk` (`user_id` ASC) VISIBLE,
    CONSTRAINT `board_to_members_user_id_fk_cascade`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`board_like`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`board_like` (
    `article_no` INT NOT NULL,
    `user_id` VARCHAR(16) NOT NULL,
    `is_done` TINYINT(1) NOT NULL DEFAULT '0',
    PRIMARY KEY (`article_no`, `user_id`),
    FOREIGN KEY (`article_no`)
    REFERENCES `enjoytrip`.`board` (`article_no`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`) ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`comment`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`comment` (
                                                     `comment_id` INT NOT NULL AUTO_INCREMENT,
                                                     `content` VARCHAR(200) NOT NULL,
    `user_id` VARCHAR(16) NOT NULL,
    `article_no` INT NOT NULL,
    `comment_like` INT NULL DEFAULT '0',
    `register_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`comment_id`),
    INDEX `user_id` (`user_id` ASC) VISIBLE,
    INDEX `article_no` (`article_no` ASC) VISIBLE,
    CONSTRAINT `comment_ibfk_1`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE,
    CONSTRAINT `comment_ibfk_2`
    FOREIGN KEY (`article_no`)
    REFERENCES `enjoytrip`.`board` (`article_no`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`file_info`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`file_info` (
                                                       `file_info_id` INT NOT NULL AUTO_INCREMENT,
                                                       `save_folder` VARCHAR(45) NOT NULL,
    `original_file` VARCHAR(50) NOT NULL,
    `save_file` VARCHAR(50) NOT NULL,
    PRIMARY KEY (`file_info_id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 3
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`file_manager`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`file_manager` (
                                                          `file_manager_id` INT NOT NULL AUTO_INCREMENT,
                                                          `reference_id` INT NOT NULL,
                                                          `reference_type` VARCHAR(50) NOT NULL,
    `file_info_id` INT NOT NULL,
    PRIMARY KEY (`file_manager_id`),
    INDEX `fk_file_info` (`file_info_id` ASC) VISIBLE,
    CONSTRAINT `fk_file_info`
    FOREIGN KEY (`file_info_id`)
    REFERENCES `enjoytrip`.`file_info` (`file_info_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    AUTO_INCREMENT = 2
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`hot_place`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`hot_place` (
                                                       `hot_place_id` INT NOT NULL AUTO_INCREMENT,
                                                       `location` VARCHAR(50) NOT NULL,
    `latitude` DECIMAL(11,7) NOT NULL,
    `longitude` DECIMAL(11,7) NOT NULL,
    `visit_time` TIMESTAMP NULL DEFAULT NULL,
    `place_type` VARCHAR(50) NOT NULL,
    `content` TEXT NULL DEFAULT NULL,
    `user_id` VARCHAR(16) NOT NULL,
    PRIMARY KEY (`hot_place_id`),
    INDEX `fk_hot_place` (`user_id` ASC) VISIBLE,
    CONSTRAINT `fk_hot_place`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    AUTO_INCREMENT = 5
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
-- Table `enjoytrip`.`pick_place`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`pick_place` (
                                                        `pick_place_id` INT NOT NULL AUTO_INCREMENT,
                                                        `latitude` DECIMAL(11,7) NOT NULL,
    `longitude` DECIMAL(11,7) NOT NULL,
    `location` VARCHAR(50) NOT NULL,
    `memo` TEXT NULL DEFAULT NULL,
    PRIMARY KEY (`pick_place_id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_plan`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_plan` (
                                                       `trip_plan_id` INT NOT NULL AUTO_INCREMENT,
                                                       `represent_latitude` DECIMAL(11,7) NOT NULL,
    `represent_longitude` DECIMAL(11,7) NOT NULL,
    `plan_title` VARCHAR(50) NOT NULL,
    `content` TEXT NULL DEFAULT NULL,
    `represent_location` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`trip_plan_id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 22
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`invite`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`invite` (
                                                    `invite_id` INT NOT NULL AUTO_INCREMENT,
                                                    `from_user_id` VARCHAR(16) NOT NULL,
    `to_user_id` VARCHAR(16) NOT NULL,
    `trip_plan_id` INT NOT NULL,
    `plan_title` VARCHAR(50) NOT NULL,
    PRIMARY KEY (`invite_id`),
    INDEX `from_user_id` (`from_user_id` ASC) VISIBLE,
    INDEX `to_user_id` (`to_user_id` ASC) VISIBLE,
    INDEX `trip_plan_id` (`trip_plan_id` ASC) VISIBLE,
    CONSTRAINT `invite_ibfk_1`
    FOREIGN KEY (`from_user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE,
    CONSTRAINT `invite_ibfk_2`
    FOREIGN KEY (`to_user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE,
    CONSTRAINT `invite_ibfk_3`
    FOREIGN KEY (`trip_plan_id`)
    REFERENCES `enjoytrip`.`trip_plan` (`trip_plan_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;



-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_detail`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_detail` (
                                                         `trip_detail_id` INT NOT NULL AUTO_INCREMENT,
                                                         `trip_order` INT NOT NULL,
                                                         `latitude` DECIMAL(11,7) NOT NULL,
    `longitude` DECIMAL(11,7) NOT NULL,
    `location` VARCHAR(50) NOT NULL,
    `trip_plan_id` INT NOT NULL,
    PRIMARY KEY (`trip_detail_id`),
    INDEX `fk_trip_plan` (`trip_plan_id` ASC) VISIBLE,
    CONSTRAINT `fk_trip_plan`
    FOREIGN KEY (`trip_plan_id`)
    REFERENCES `enjoytrip`.`trip_plan` (`trip_plan_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    AUTO_INCREMENT = 30
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`trip_member`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`trip_member` (
                                                         `trip_plan_id` INT NOT NULL,
                                                         `user_id` VARCHAR(16) NOT NULL,
    PRIMARY KEY (`trip_plan_id`, `user_id`),
    INDEX `fk_user_trip_member` (`user_id` ASC) VISIBLE,
    CONSTRAINT `fk_plan_trip_member`
    FOREIGN KEY (`trip_plan_id`)
    REFERENCES `enjoytrip`.`trip_plan` (`trip_plan_id`)
    ON DELETE CASCADE,
    CONSTRAINT `fk_user_trip_member`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `enjoytrip`.`user_pick`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `enjoytrip`.`user_pick` (
                                                       `pick_place_id` INT NOT NULL,
                                                       `user_id` VARCHAR(16) NOT NULL,
    PRIMARY KEY (`pick_place_id`, `user_id`),
    INDEX `user_id` (`user_id` ASC) VISIBLE,
    CONSTRAINT `user_pick_ibfk_1`
    FOREIGN KEY (`pick_place_id`)
    REFERENCES `enjoytrip`.`pick_place` (`pick_place_id`)
    ON DELETE CASCADE,
    CONSTRAINT `user_pick_ibfk_2`
    FOREIGN KEY (`user_id`)
    REFERENCES `enjoytrip`.`members` (`user_id`)
    ON DELETE CASCADE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
