INSERT INTO authors (id, name) VALUES (1, 'Robert C. Martin');
INSERT INTO authors (id, name) VALUES (2, 'Joshua Bloch');
INSERT INTO authors (id, name) VALUES (3, 'Martin Fowler');

INSERT INTO books (id, title, author_name, price, available, author_id)
VALUES (1, 'Clean Code', 'Robert C. Martin', 350000, true, 1);

INSERT INTO books (id, title, author_name, price, available, author_id)
VALUES (2, 'Clean Architecture', 'Robert C. Martin', 380000, false, 1);

INSERT INTO books (id, title, author_name, price, available, author_id)
VALUES (3, 'Effective Java', 'Joshua Bloch', 420000, true, 2);

INSERT INTO books (id, title, author_name, price, available, author_id)
VALUES (4, 'Refactoring', 'Martin Fowler', 95000, true, 3);
