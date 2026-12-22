INSERT INTO categories (id, name) VALUES (1, 'Electronics');
INSERT INTO categories (id, name) VALUES (2, 'Books');
INSERT INTO categories (id, name) VALUES (3, 'Clothing');

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (1, 'ELEC-01', 'Mechanical Keyboard', 1500000, 900000, 10, true, 1);

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (2, 'ELEC-02', 'Wireless Mouse', 800000, 450000, 20, true, 1);

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (3, 'ELEC-03', 'USB-C Hub', 600000, 300000, 15, true, 1);

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (4, 'BOOK-01', 'Clean Code', 350000, 200000, 8, true, 2);

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (5, 'BOOK-02', 'Effective Java', 420000, 250000, 5, true, 2);

INSERT INTO products (id, sku, name, price, cost_price, stock, active, category_id)
VALUES (6, 'CLOT-01', 'Basic T-Shirt', 200000, 90000, 30, true, 3);
