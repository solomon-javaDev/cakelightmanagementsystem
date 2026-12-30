CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    customer_name VARCHAR(255) NOT NULL,
    contact_phone VARCHAR(255) NOT NULL,
    order_date DATE NOT NULL,
    delivery_date DATE,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP
);

INSERT INTO permissions (name, description) VALUES
    ('ORDER_EDIT', 'Edit order customer and scheduling details'),
    ('ORDER_DELETE', 'Soft-delete orders');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
CROSS JOIN permissions p
WHERE r.name IN ('OWNER', 'MANAGER', 'BAKER', 'SALES', 'INVENTORY')
  AND p.name = 'ORDER_CREATE'
  AND NOT EXISTS (
      SELECT 1
      FROM role_permissions rp
      WHERE rp.role_id = r.id AND rp.permission_id = p.id
  );

DELETE FROM role_permissions
WHERE role_id = (SELECT id FROM roles WHERE name = 'CUSTOMER')
  AND permission_id = (SELECT id FROM permissions WHERE name = 'ORDER_CREATE');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
CROSS JOIN permissions p
WHERE r.name IN ('OWNER', 'MANAGER', 'SALES')
  AND p.name = 'ORDER_EDIT'
  AND NOT EXISTS (
      SELECT 1
      FROM role_permissions rp
      WHERE rp.role_id = r.id AND rp.permission_id = p.id
  );

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
CROSS JOIN permissions p
WHERE r.name IN ('OWNER', 'MANAGER')
  AND p.name = 'ORDER_DELETE'
  AND NOT EXISTS (
      SELECT 1
      FROM role_permissions rp
      WHERE rp.role_id = r.id AND rp.permission_id = p.id
  );
