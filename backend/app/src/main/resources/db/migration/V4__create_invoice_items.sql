CREATE TABLE invoice_items (
     id BIGINT GENERATED ALWAYS AS IDENTITY(START WITH 1 INCREMENT BY 1)
    PRIMARY KEY,
    invoice_id BIGINT REFERENCES invoices(id) ON DELETE CASCADE,
    product_name VARCHAR(150),
    product_description VARCHAR(150),
    subtotal NUMERIC(12,2),
    gst_rate NUMERIC(5,2),
    tax_amount NUMERIC(12,2),
    final_price NUMERIC(12,2)
);