CREATE TABLE purchases (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    purchase_id VARCHAR(50) UNIQUE,
    purchase_date TIMESTAMP,
    supplier_name VARCHAR(150),
    supplier_gstin VARCHAR(15),
    subtotal NUMERIC(12,2),
    gst_rate NUMERIC(5,2),
    tax_amount NUMERIC(12,2),
    discount NUMERIC(12,2),
    total NUMERIC(12,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);