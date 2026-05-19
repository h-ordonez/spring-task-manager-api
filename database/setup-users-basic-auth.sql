USE task_manager;

DROP TABLE IF EXISTS authorities;
DROP TABLE IF EXISTS users;

-- Create tables

CREATE TABLE users (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(68) NOT NULL,
    enabled TINYINT NOT NULL
);

CREATE TABLE authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users
        FOREIGN KEY(username)
        REFERENCES users(username)
);

CREATE UNIQUE INDEX ix_auth_username
ON authorities (username, authority);

-- Populate tables

INSERT INTO users
VALUES
('john', '{noop}test123', 1),
('admin', '{noop}admin123', 1);

INSERT INTO authorities
VALUES
('john', 'ROLE_USER'),
('admin', 'ROLE_ADMIN');




