CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    email VARCHAR(100)
);

INSERT IGNORE INTO students (id, name, age, email) VALUES
(1, 'Rahul', 20, 'rahul@gmail.com'),
(2, 'Priya', 21, 'priya@gmail.com'),
(3, 'Amit', 22, 'amit@gmail.com');

DROP PROCEDURE IF EXISTS getStudent;

DELIMITER //
CREATE PROCEDURE getStudent()
BEGIN
    SELECT * FROM students;
END //
DELIMITER ;

SELECT * FROM students;
