CREATE DATABASE IF NOT EXISTS event_management;
USE  event_management;

CREATE TABLE IF NOT EXISTS equipment (
                                         id BIGINT NOT NULL AUTO_INCREMENT,
                                         created_at DATETIME(6),
                                         name VARCHAR(255) NOT NULL,
                                         status VARCHAR(255) NOT NULL,
                                         type VARCHAR(255) NOT NULL,
                                         PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS photos (
                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                      file_name VARCHAR(255) NOT NULL,
                                      metadata TEXT,
                                      shoot_id BIGINT NOT NULL,
                                      uploaded_at DATETIME(6),
                                      PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS shoots (
                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                      created_at DATETIME(6),
                                      details TEXT NOT NULL,
                                      event_date DATETIME(6) NOT NULL,
                                      location VARCHAR(255) NOT NULL,
                                      photographer_id VARCHAR(255) NOT NULL,
                                      status VARCHAR(255) NOT NULL,
                                      PRIMARY KEY (id)
) ENGINE=InnoDB;