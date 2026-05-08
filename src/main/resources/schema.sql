CREATE TABLE IF NOT EXISTS hello_message (
    id INT AUTO_INCREMENT PRIMARY KEY,
    message VARCHAR(255) NOT NULL
);

INSERT INTO hello_message (message) VALUES ('Hello, World! This is Spring Cloud + Spring MVC + MyBatis.');
