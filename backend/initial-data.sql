-- Initial Data for AgriConnect Database
-- This script can be run after database creation to populate sample data

-- Insert Sample Users
INSERT INTO users (name, email, password, phone, address, role, is_active, created_at, updated_at) VALUES
('Ramesh Kumar', 'ramesh@email.com', 'password123', '+91-9876543210', 'Village Naugpur, Madhya Pradesh', 'FARMER', true, NOW(), NOW()),
('Priya Singh', 'priya@email.com', 'password123', '+91-9876543211', 'District Hospital, New Delhi', 'EXPERT', true, NOW(), NOW()),
('Admin User', 'admin@email.com', 'admin123', '+91-9876543212', 'Head Office, New Delhi', 'ADMIN', true, NOW(), NOW()),
('Public User', 'public@email.com', 'password123', '+91-9876543213', 'Any Address', 'PUBLIC', true, NOW(), NOW()),
('Farmer Two', 'farmer2@email.com', 'password123', '+91-9876543214', 'Village Sitapur, Uttar Pradesh', 'FARMER', true, NOW(), NOW());

-- Insert Sample Schemes
INSERT INTO schemes (title, description, image, details, eligibility, benefits, application_process, is_active, created_at, updated_at) VALUES
('PM-KISAN', 'Pradhan Mantri Kisan Samman Nidhi', 'https://example.com/pm-kisan.jpg', 
'Scheme provides income support to farmers', 
'Small and marginal farmers with landholding up to 2 hectares', 
'Rs. 6000 per year in three installments of Rs. 2000', 
'Apply online at pmkisan.gov.in', true, NOW(), NOW()),

('Soil Health Card', 'Soil Health Card Scheme', 'https://example.com/soil-health.jpg',
'Free soil testing and health cards',
'All farmers',
'Free soil analysis and recommendations',
'Contact local agricultural department',
true, NOW(), NOW()),

('Crop Insurance', 'Pradhan Mantri Fasal Bima Yojana', 'https://example.com/fasal-bima.jpg',
'Insurance coverage for crops',
'All farmers growing notified crops',
'Insurance coverage up to 72% of sum assured',
'Apply through banks or designated centers',
true, NOW(), NOW());

-- Insert Sample Expert Services
INSERT INTO expert_service (expert_id, title, description, image, details, price, duration, is_active, created_at, updated_at) VALUES
(2, 'Crop Advisory', 'Expert consultation for crop selection and farming practices', 'https://example.com/crop-advisory.jpg',
'One-on-one consultation with certified agricultural experts for optimal crop selection and farming techniques', 500.00, '1 hour', true, NOW(), NOW()),

(2, 'Soil Testing', 'Scientific soil analysis and recommendations', 'https://example.com/soil-testing.jpg',
'Comprehensive soil testing with recommendations for fertilizer and amendments', 300.00, '1-2 days', true, NOW(), NOW()),

(2, 'Pest Management', 'Integrated pest management solutions', 'https://example.com/pest-mgmt.jpg',
'Expert guidance for eco-friendly pest management and disease control', 400.00, '2 hours', true, NOW(), NOW());

-- Insert Sample Public Programs
INSERT INTO public_program (title, description, image, details, location, date, organizer, is_active, created_at, updated_at) VALUES
('Soil Health Camp', 'Free soil testing and awareness camp', 'https://example.com/health-camp.jpg',
'Comprehensive soil health examination and awareness program for farmers',
'Village Naugpur, Madhya Pradesh', '2024-02-15', 'Agricultural Department', true, NOW(), NOW()),

('Farm Visit Program', 'Expert farm visits for crop guidance', 'https://example.com/farm-visit.jpg',
'Expert agricultural professionals visiting farms for on-field guidance and consultations',
'Multiple Villages, Uttar Pradesh', '2024-02-20', 'State Agricultural University', true, NOW(), NOW()),

('Organic Farming Workshop', 'Training on organic farming practices', 'https://example.com/organic-workshop.jpg',
'Workshop on organic farming methods and certification process',
'District Training Center, New Delhi', '2024-02-25', 'NAB (National Association of Biodynamic)', true, NOW(), NOW());

-- Insert Sample Contacts
INSERT INTO contact (name, email, subject, message, status, created_at, updated_at) VALUES
('Suresh Patel', 'suresh@email.com', 'Query about PM-KISAN', 'I want to know more about PM-KISAN scheme eligibility', 'PENDING', NOW(), NOW()),
('Meera Sharma', 'meera@email.com', 'Expert Service', 'Need crop advisory for wheat farming', 'REVIEWED', NOW(), NOW()),
('Ravi Singh', 'ravi@email.com', 'Public Program', 'When is the next soil health camp?', 'REPLIED', 'Please check our public programs section for upcoming events', NOW(), NOW());
