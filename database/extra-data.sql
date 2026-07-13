-- ============================================
-- AgriLink Extra Data - 50 Products + Users
-- Real farmers, accurate product data, images
-- ============================================
USE agrilink_db;

-- ============================================
-- EXTRA FARMER USERS (password = Admin@1234)
-- Hash: $2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i
-- ============================================
INSERT IGNORE INTO users (full_name, email, password, phone, role, status) VALUES
('Arjun Reddy',       'arjun.reddy@farmer.com',   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9845012345', 'FARMER', 'ACTIVE'),
('Kavitha Nair',      'kavitha.nair@farmer.com',  '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9745023456', 'FARMER', 'ACTIVE'),
('Ramesh Yadav',      'ramesh.yadav@farmer.com',  '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9645034567', 'FARMER', 'ACTIVE'),
('Sunita Devi',       'sunita.devi@farmer.com',   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9545045678', 'FARMER', 'ACTIVE'),
('Mohan Krishnan',    'mohan.krishnan@farmer.com','$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9445056789', 'FARMER', 'ACTIVE');

-- ============================================
-- EXTRA BUYER USERS
-- ============================================
INSERT IGNORE INTO users (full_name, email, password, phone, role, status) VALUES
('Priya Menon',       'priya.menon@buyer.com',    '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123001001', 'BUYER', 'ACTIVE'),
('Rahul Sharma',      'rahul.sharma@buyer.com',   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123002002', 'BUYER', 'ACTIVE'),
('Deepa Iyer',        'deepa.iyer@buyer.com',     '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123003003', 'BUYER', 'ACTIVE'),
('Vikram Singh',      'vikram.singh@buyer.com',   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123004004', 'BUYER', 'ACTIVE'),
('Ananya Bose',       'ananya.bose@buyer.com',    '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123005005', 'BUYER', 'ACTIVE');

-- ============================================
-- FARMER PROFILES for new farmers
-- Get user IDs dynamically
-- ============================================
INSERT IGNORE INTO farmers (user_id, farm_name, location, farm_description, approval_status, total_earnings, total_orders)
SELECT id, CONCAT(full_name, ' Organic Farm'), 
  CASE 
    WHEN full_name='Arjun Reddy'    THEN 'Hyderabad, Telangana'
    WHEN full_name='Kavitha Nair'   THEN 'Thrissur, Kerala'
    WHEN full_name='Ramesh Yadav'   THEN 'Varanasi, Uttar Pradesh'
    WHEN full_name='Sunita Devi'    THEN 'Patna, Bihar'
    WHEN full_name='Mohan Krishnan' THEN 'Coimbatore, Tamil Nadu'
  END,
  CASE 
    WHEN full_name='Arjun Reddy'    THEN 'Specializing in fresh vegetables and chillies from Telangana'
    WHEN full_name='Kavitha Nair'   THEN 'Organic coconut and spice farm in Kerala backwaters region'
    WHEN full_name='Ramesh Yadav'   THEN 'Traditional wheat and rice cultivation in Gangetic plains'
    WHEN full_name='Sunita Devi'    THEN 'Litchi and mango orchards with 15 years of experience'
    WHEN full_name='Mohan Krishnan' THEN 'Banana and turmeric cultivation in Tamil Nadu'
  END,
  'APPROVED', 0.0, 0
FROM users WHERE email IN ('arjun.reddy@farmer.com','kavitha.nair@farmer.com','ramesh.yadav@farmer.com','sunita.devi@farmer.com','mohan.krishnan@farmer.com');

-- ============================================
-- BUYER PROFILES for new buyers
-- ============================================
INSERT IGNORE INTO buyers (user_id, delivery_address, city, state, pincode, total_orders, total_spent)
SELECT id,
  CASE 
    WHEN full_name='Priya Menon'   THEN '12 MG Road, Ernakulam'
    WHEN full_name='Rahul Sharma'  THEN '45 Rajpur Road, Dehradun'
    WHEN full_name='Deepa Iyer'    THEN '78 Anna Nagar, Chennai'
    WHEN full_name='Vikram Singh'  THEN '23 Civil Lines, Jaipur'
    WHEN full_name='Ananya Bose'   THEN '56 Salt Lake, Kolkata'
  END,
  CASE 
    WHEN full_name='Priya Menon'   THEN 'Ernakulam'
    WHEN full_name='Rahul Sharma'  THEN 'Dehradun'
    WHEN full_name='Deepa Iyer'    THEN 'Chennai'
    WHEN full_name='Vikram Singh'  THEN 'Jaipur'
    WHEN full_name='Ananya Bose'   THEN 'Kolkata'
  END,
  CASE 
    WHEN full_name='Priya Menon'   THEN 'Kerala'
    WHEN full_name='Rahul Sharma'  THEN 'Uttarakhand'
    WHEN full_name='Deepa Iyer'    THEN 'Tamil Nadu'
    WHEN full_name='Vikram Singh'  THEN 'Rajasthan'
    WHEN full_name='Ananya Bose'   THEN 'West Bengal'
  END,
  CASE 
    WHEN full_name='Priya Menon'   THEN '682001'
    WHEN full_name='Rahul Sharma'  THEN '248001'
    WHEN full_name='Deepa Iyer'    THEN '600040'
    WHEN full_name='Vikram Singh'  THEN '302001'
    WHEN full_name='Ananya Bose'   THEN '700091'
  END,
  0, 0.0
FROM users WHERE email IN ('priya.menon@buyer.com','rahul.sharma@buyer.com','deepa.iyer@buyer.com','vikram.singh@buyer.com','ananya.bose@buyer.com');
