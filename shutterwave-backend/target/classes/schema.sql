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

CREATE TABLE IF NOT EXISTS vendors (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       name VARCHAR(255) NOT NULL,
                                       contact_info VARCHAR(255),
                                       availability VARCHAR(255) NOT NULL,
                                       created_at DATETIME(6),
                                       PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS contracts (
                                         id BIGINT NOT NULL AUTO_INCREMENT,
                                         vendor_id BIGINT NOT NULL,
                                         contract_details TEXT NOT NULL,
                                         purchase_order_number VARCHAR(255) NOT NULL,
                                         status VARCHAR(255) NOT NULL,
                                         created_at DATETIME(6),
                                         PRIMARY KEY (id),
                                         FOREIGN KEY (vendor_id) REFERENCES vendors(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS clients (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       username VARCHAR(255) NOT NULL,
                                       password VARCHAR(255) NOT NULL,
                                       created_at DATETIME(6),
                                       PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bookings (
                                        id BIGINT NOT NULL AUTO_INCREMENT,
                                        client_id BIGINT NOT NULL,
                                        shoot_id BIGINT NOT NULL,
                                        status VARCHAR(255) NOT NULL,
                                        created_at DATETIME(6),
                                        PRIMARY KEY (id),
                                        FOREIGN KEY (client_id) REFERENCES clients(id),
                                        FOREIGN KEY (shoot_id) REFERENCES shoots(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS invoices (
                                        id BIGINT NOT NULL AUTO_INCREMENT,
                                        shoot_id BIGINT NOT NULL,
                                        amount DOUBLE NOT NULL,
                                        status VARCHAR(255) NOT NULL,
                                        created_at DATETIME(6),
                                        PRIMARY KEY (id),
                                        FOREIGN KEY (shoot_id) REFERENCES shoots(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS reports (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       event_id BIGINT NOT NULL,
                                       revenue DOUBLE NOT NULL,
                                       date DATETIME(6),
                                       PRIMARY KEY (id),
                                       FOREIGN KEY (event_id) REFERENCES shoots(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS audit_logs (
                                          id BIGINT NOT NULL AUTO_INCREMENT,
                                          action VARCHAR(255) NOT NULL,
                                          timestamp DATETIME(6) NOT NULL,
                                          user VARCHAR(255),
                                          PRIMARY KEY (id)
) ENGINE=InnoDB;