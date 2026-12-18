-- ============================================
-- Insert test accounts
-- ============================================

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-001', 'CUST-001', 5000.00, 'USD', 'ACTIVE',
        DATEADD('MONTH', -6, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 0);

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-002', 'CUST-002', 3000.00, 'USD', 'ACTIVE',
        DATEADD('MONTH', -3, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 0);

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-003', 'CUST-003', 10000.00, 'USD', 'ACTIVE',
        DATEADD('YEAR', -1, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 0);

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-004', 'CUST-004', 500.00, 'USD', 'SUSPENDED',
        DATEADD('MONTH', -1, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 0);

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-005', 'CUST-005', 2000.00, 'USD', 'ACTIVE',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO accounts (account_id, customer_id, balance, currency, status, created_at, updated_at, version)
VALUES ('ACC-006', 'CUST-006', 4000.00, 'EUR', 'ACTIVE',
        DATEADD('MONTH', -2, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 0);
