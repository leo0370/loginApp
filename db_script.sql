CREATE DATABASE myconstruction;
USE myconstruction;

CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL
);

INSERT INTO usuarios (username, password)
VALUES ('admin', 'admin123'), ('usuario', '1234');
