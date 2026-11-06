USE library_db;

INSERT INTO users(name, password_hash)
VALUES(
    'shu', '$2a$10$lMbYWk3vQXHkQboTjsU9o.R4FWNdjWv5i8HkKmGiu.5gU4g2H54X6'
);

INSERT INTO books(title, author, isbn, total_copies, available_copies)
VALUES
('One Piece', 'Eiichiro Oda', '978-0-000000-00-1', 5, 5),
('Fellowship of the Ring', 'J.R.R. Tolkien', '978-0-000000-00-2',  5, 5),
('The Way of Kings', 'Brandon Sanderson', '978-0-000000-00-3', 5, 5),
('Harry Potter and the Prisoner of Azkaban', 'J.K. Rowling', '978-0-000000-00-4', 5, 5),
('Harry Potter and the Philosopher''s Stone', 'J.K. Rowling', '978-0-000000-00-5', 5, 5);

INSERT INTO members (name, email) VALUES
('Aisha Rahman', 'aisha.rahman@example.com'),
('Rohan Das', 'rohan.das@example.com'),
('Meera Nair', 'meera.nair@example.com'),
('Daniel Fernandes', 'daniel.fernandes@example.com'),
('Priya Sharma', 'priya.sharma@example.com');

