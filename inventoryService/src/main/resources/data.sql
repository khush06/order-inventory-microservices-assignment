-- Products
INSERT INTO product (id, name,type) VALUES (101, 'Television','HOME_APPLIANCES');
INSERT INTO product (id, name,type) VALUES (102, 'Refrigerator','HOME_APPLIANCES');

-- Inventory Batches for Television
INSERT INTO inventory_batches (id, batch_number, quantity, expiry_date, product_id)
VALUES (1, 'T-001', 50, '2025-12-31', 101);

INSERT INTO inventory_batches (id, batch_number, quantity, expiry_date, product_id)
VALUES (2, 'T-002', 30, '2025-10-15', 101);

INSERT INTO inventory_batches (id, batch_number, quantity, expiry_date, product_id)
VALUES (3, 'T-003', 20, '2026-01-10', 101);

-- Inventory Batches for Refrigerator
INSERT INTO inventory_batches (id, batch_number, quantity, expiry_date, product_id)
VALUES (4, 'R-001', 100, '2025-09-30', 102);

INSERT INTO inventory_batches (id, batch_number, quantity, expiry_date, product_id)
VALUES (5, 'R-002', 150, '2026-02-20', 102);
