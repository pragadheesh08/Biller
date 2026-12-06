CREATE TABLE invoices (
     id BIGINT GENERATED ALWAYS AS IDENTITY(START WITH 1 INCREMENT BY 1)
    PRIMARY KEY,
    invoice_id VARCHAR(50),
    invoice_date TIMESTAMP,
    customer_id BIGINT REFERENCES customers(id),
    subtotal NUMERIC(12,2),
    tax_amount NUMERIC(12,2),
    discount NUMERIC(12,2),
    total NUMERIC(12,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);