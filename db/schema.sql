DROP DATABASE IF EXISTS library_db;

CREATE DATABASE library_db;

USE library_db;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(99) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE books(
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(99) NOT NULL,
    author VARCHAR(99) NOT NULL,
    isbn VARCHAR(17) NOT NULL UNIQUE,
    total_copies INT NOT NULL CHECK(total_copies >= 0),
    available_copies INT NOT NULL CHECK(available_copies >= 0),
    CHECK(available_copies <= total_copies)
);

CREATE TABLE members(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(99) NOT NULL,
    email VARCHAR(99) NOT NULL UNIQUE
);

CREATE TABLE issues(
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    issue_date DATE NOT NULL DEFAULT(CURRENT_DATE),
    return_date DATE,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id),
    CHECK(return_date IS NULL OR return_date >= issue_date)
);
