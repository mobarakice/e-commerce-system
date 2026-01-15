-- Create schemas for each module (database-per-module pattern)
-- Each module owns its own schema and tables

CREATE SCHEMA IF NOT EXISTS user_module;
CREATE SCHEMA IF NOT EXISTS product_module;
CREATE SCHEMA IF NOT EXISTS order_module;
CREATE SCHEMA IF NOT EXISTS payment_module;
CREATE SCHEMA IF NOT EXISTS inventory_module;
CREATE SCHEMA IF NOT EXISTS coupon_module;

-- Grant permissions
GRANT ALL PRIVILEGES ON SCHEMA user_module TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA product_module TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA order_module TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA payment_module TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA inventory_module TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA coupon_module TO postgres;
