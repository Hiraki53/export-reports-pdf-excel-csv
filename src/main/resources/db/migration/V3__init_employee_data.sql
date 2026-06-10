INSERT INTO public.products
(id, category_id, "name", description, price, stock_quantity, created_at)
VALUES(nextVal('hibernate_sequence'), 2, 'Laptop', 'This is Laptop', 4999, 50, CURRENT_TIMESTAMP);