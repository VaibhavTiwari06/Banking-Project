-- PostgreSQL schema for Enterprise Banking Application

CREATE SCHEMA IF NOT EXISTS banking_app;

CREATE TABLE IF NOT EXISTS banking_app.roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mobile VARCHAR(20) NOT NULL,
    role_id INT NOT NULL REFERENCES banking_app.roles(id),
    enabled BOOLEAN DEFAULT TRUE,
    blocked BOOLEAN DEFAULT FALSE,
    deactivated BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.accounts (
    id SERIAL PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL UNIQUE,
    ifsc VARCHAR(20) NOT NULL,
    branch VARCHAR(100) NOT NULL,
    balance NUMERIC(19,2) NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL,
    account_type VARCHAR(50) NOT NULL,
    user_id INT NOT NULL REFERENCES banking_app.users(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.transactions (
    transaction_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    sender_account_id INT REFERENCES banking_app.accounts(id),
    receiver_account_id INT REFERENCES banking_app.accounts(id),
    amount NUMERIC(19,2) NOT NULL,
    transaction_type VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    remarks VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.beneficiaries (
    id SERIAL PRIMARY KEY,
    owner_account_id INT NOT NULL REFERENCES banking_app.accounts(id) ON DELETE CASCADE,
    beneficiary_account_number VARCHAR(20) NOT NULL,
    beneficiary_name VARCHAR(150) NOT NULL,
    ifsc VARCHAR(20) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.notifications (
    id SERIAL PRIMARY KEY,
    recipient_user_id INT NOT NULL REFERENCES banking_app.users(id) ON DELETE CASCADE,
    title VARCHAR(150) NOT NULL,
    message TEXT NOT NULL,
    seen BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.profile_update_requests (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES banking_app.users(id) ON DELETE CASCADE,
    requested_email VARCHAR(150),
    requested_mobile VARCHAR(20),
    requested_username VARCHAR(100),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    remarks VARCHAR(255),
    requested_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    reviewed_by INT REFERENCES banking_app.users(id),
    reviewed_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE IF NOT EXISTS banking_app.audit_logs (
    id SERIAL PRIMARY KEY,
    actor_user_id INT REFERENCES banking_app.users(id),
    action VARCHAR(150) NOT NULL,
    entity_name VARCHAR(100),
    entity_id VARCHAR(100),
    details TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS banking_app.refresh_tokens (
    id SERIAL PRIMARY KEY,
    token VARCHAR(500) NOT NULL UNIQUE,
    user_id INT NOT NULL REFERENCES banking_app.users(id) ON DELETE CASCADE,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_users_role_id ON banking_app.users(role_id);
CREATE INDEX IF NOT EXISTS idx_accounts_user_id ON banking_app.accounts(user_id);
CREATE INDEX IF NOT EXISTS idx_transactions_sender_account_id ON banking_app.transactions(sender_account_id);
CREATE INDEX IF NOT EXISTS idx_transactions_receiver_account_id ON banking_app.transactions(receiver_account_id);
CREATE INDEX IF NOT EXISTS idx_notifications_recipient_user_id ON banking_app.notifications(recipient_user_id);
CREATE INDEX IF NOT EXISTS idx_profile_update_requests_user_id ON banking_app.profile_update_requests(user_id);
CREATE INDEX IF NOT EXISTS idx_audit_logs_actor_user_id ON banking_app.audit_logs(actor_user_id);
