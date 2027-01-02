ALTER TABLE orders
    ADD COLUMN IF NOT EXISTS deposit NUMERIC(12, 2),
    ADD COLUMN IF NOT EXISTS balance NUMERIC(12, 2),
    ADD COLUMN IF NOT EXISTS previous_status VARCHAR(50),
    ADD COLUMN IF NOT EXISTS balance_cleared BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS balance_cleared_at TIMESTAMP;

UPDATE orders SET deposit = 0 WHERE deposit IS NULL;
ALTER TABLE orders ALTER COLUMN deposit SET DEFAULT 0;
ALTER TABLE orders ALTER COLUMN deposit SET NOT NULL;

UPDATE orders
SET balance = COALESCE(price, 0) - deposit
WHERE balance IS NULL OR balance <> COALESCE(price, 0) - deposit;
