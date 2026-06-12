ALTER TABLE order_items ADD COLUMN orders_id VARCHAR(50) NOT NULL;

ALTER TABLE order_items ADD CONSTRAINT fk_orders_order_items
    FOREIGN KEY (orders_id)
    REFERENCES orders(id);