CREATE TABLE cake_specifications (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    shape VARCHAR(50) NOT NULL,
    dimension VARCHAR(255) NOT NULL,
    tier_count INTEGER NOT NULL,
    base_flavor VARCHAR(255) NOT NULL,
    base_price_ugx NUMERIC(12, 2) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE cake_specification_icings (
    specification_id BIGINT NOT NULL,
    icing_type VARCHAR(50) NOT NULL,
    PRIMARY KEY (specification_id, icing_type),
    CONSTRAINT fk_cake_specification_icings_specification
        FOREIGN KEY (specification_id)
        REFERENCES cake_specifications (id)
        ON DELETE CASCADE
);

CREATE TABLE resale_items (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    sku VARCHAR(255) UNIQUE,
    cost_price_ugx NUMERIC(12, 2),
    selling_price_ugx NUMERIC(12, 2) NOT NULL,
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);
