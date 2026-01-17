INSERT INTO users (username, email, password, role, created_at, updated_at) VALUES 
('admin', 'admin@planmgmt.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'ADMIN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO plans (name, description, price, duration, features, is_active, created_at, updated_at) VALUES 
('Basic', 'Basic plan with essential features', 9.99, 30, '["Basic Support", "1GB Storage"]', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Premium', 'Premium plan with advanced features', 19.99, 90, '["Priority Support", "10GB Storage", "Analytics"]', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Enterprise', 'Enterprise plan for businesses', 49.99, 365, '["24/7 Support", "Unlimited Storage", "Custom Features"]', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
