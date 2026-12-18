ALTER TABLE cake_specifications
    ADD CONSTRAINT chk_cake_specifications_base_price_positive
        CHECK (base_price_ugx > 0);

ALTER TABLE resale_items
    ADD CONSTRAINT chk_resale_items_selling_price_positive
        CHECK (selling_price_ugx > 0),
    ADD CONSTRAINT chk_resale_items_stock_nonnegative
        CHECK (stock_quantity >= 0);
