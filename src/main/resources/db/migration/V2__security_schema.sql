-- V2__security_schema.sql
-- Security, Users, Roles, Permissions, and Password Reset Tokens

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
    failed_logins INTEGER NOT NULL DEFAULT 0,
    locked_until TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE permissions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE
);

CREATE TABLE role_permissions (
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_role_permissions_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE,
    CONSTRAINT fk_role_permissions_permission FOREIGN KEY (permission_id) REFERENCES permissions (id) ON DELETE CASCADE
);

CREATE TABLE password_reset_tokens (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    token_hash VARCHAR(255) NOT NULL UNIQUE,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    used BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_password_reset_tokens_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

-- Seed Initial Permissions
INSERT INTO permissions (name, description) VALUES
('PRODUCT_VIEW', 'View catalogue products'),
('PRODUCT_CREATE', 'Create catalogue products'),
('PRODUCT_EDIT', 'Edit catalogue products'),
('PRODUCT_PRICE_UPDATE', 'Update catalogue product prices'),
('PRODUCT_AVAILABILITY_UPDATE', 'Update catalogue product availability'),
('PRODUCT_PUBLISH', 'Publish or unpublish catalogue products'),
('ORDER_CREATE', 'Create orders'),
('ORDER_VIEW_OWN', 'View own customer orders'),
('ORDER_VIEW_ALL', 'View all orders across bakery'),
('ORDER_PROCESS', 'Process and transition order stages'),
('PRODUCTION_VIEW', 'View production batches and tasks'),
('PRODUCTION_UPDATE', 'Update production batch status'),
('STOCK_VIEW', 'View stock and inventory levels'),
('STOCK_ADJUST', 'Adjust stock and inventory quantities'),
('EMPLOYEE_MANAGE', 'Manage employee accounts'),
('ROLE_ASSIGN', 'Assign or revoke roles to users'),
('FINANCIAL_REPORT_VIEW', 'View financial and revenue reports'),
('AUDIT_LOG_VIEW', 'View system audit logs');

-- Seed Initial Roles
INSERT INTO roles (name, description) VALUES
('OWNER', 'Bakery Owner with full system access'),
('MANAGER', 'Bakery Manager'),
('BAKER', 'Production & Kitchen Baker'),
('SALES', 'Sales & Counter Staff'),
('INVENTORY', 'Inventory & Stock Keeper'),
('CUSTOMER', 'Public Customer');

-- Map Role Permissions according to Matrix:
-- OWNER gets ALL permissions
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p WHERE r.name = 'OWNER';

-- MANAGER permissions:
-- PRODUCT_VIEW, PRODUCT_CREATE, PRODUCT_EDIT, PRODUCT_AVAILABILITY_UPDATE, PRODUCT_PUBLISH, ORDER_CREATE, ORDER_VIEW_ALL, ORDER_PROCESS, PRODUCTION_VIEW, PRODUCTION_UPDATE, STOCK_VIEW, STOCK_ADJUST, AUDIT_LOG_VIEW
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.name = 'MANAGER' AND p.name IN (
    'PRODUCT_VIEW', 'PRODUCT_CREATE', 'PRODUCT_EDIT', 'PRODUCT_AVAILABILITY_UPDATE',
    'PRODUCT_PUBLISH', 'ORDER_CREATE', 'ORDER_VIEW_ALL', 'ORDER_PROCESS',
    'PRODUCTION_VIEW', 'PRODUCTION_UPDATE', 'STOCK_VIEW', 'STOCK_ADJUST', 'AUDIT_LOG_VIEW'
);

-- BAKER permissions:
-- PRODUCT_VIEW, PRODUCT_AVAILABILITY_UPDATE, ORDER_VIEW_ALL, ORDER_PROCESS, PRODUCTION_VIEW, PRODUCTION_UPDATE, STOCK_VIEW
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.name = 'BAKER' AND p.name IN (
    'PRODUCT_VIEW', 'PRODUCT_AVAILABILITY_UPDATE', 'ORDER_VIEW_ALL', 'ORDER_PROCESS',
    'PRODUCTION_VIEW', 'PRODUCTION_UPDATE', 'STOCK_VIEW'
);

-- SALES permissions:
-- PRODUCT_VIEW, PRODUCT_AVAILABILITY_UPDATE, ORDER_CREATE, ORDER_VIEW_ALL, ORDER_PROCESS, STOCK_VIEW
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.name = 'SALES' AND p.name IN (
    'PRODUCT_VIEW', 'PRODUCT_AVAILABILITY_UPDATE', 'ORDER_CREATE', 'ORDER_VIEW_ALL',
    'ORDER_PROCESS', 'STOCK_VIEW'
);

-- INVENTORY permissions:
-- PRODUCT_VIEW, STOCK_VIEW, STOCK_ADJUST
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.name = 'INVENTORY' AND p.name IN (
    'PRODUCT_VIEW', 'STOCK_VIEW', 'STOCK_ADJUST'
);

-- CUSTOMER permissions:
-- PRODUCT_VIEW, ORDER_CREATE, ORDER_VIEW_OWN
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.name = 'CUSTOMER' AND p.name IN (
    'PRODUCT_VIEW', 'ORDER_CREATE', 'ORDER_VIEW_OWN'
);
