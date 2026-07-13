-- ============================================
-- AgriLink - Dairy Products Data
-- 2 Dairy Farmers + 15 Dairy Products
-- ============================================
USE agrilink_db;

-- ============================================
-- DAIRY FARMER USERS (password = Admin@1234)
-- ============================================
INSERT IGNORE INTO users (full_name, email, password, phone, role, status) VALUES
('Gurpreet Singh',   'gurpreet.dairy@farmer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9855011111', 'FARMER', 'ACTIVE'),
('Lakshmi Venkat',   'lakshmi.dairy@farmer.com',  '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9755022222', 'FARMER', 'ACTIVE');

-- Update passwords to match Admin@1234
UPDATE users SET password = (SELECT password FROM (SELECT password FROM users WHERE email='admin@agrilink.com') AS tmp)
WHERE email IN ('gurpreet.dairy@farmer.com', 'lakshmi.dairy@farmer.com');

-- ============================================
-- DAIRY FARMER PROFILES
-- ============================================
INSERT IGNORE INTO farmers (user_id, farm_name, location, farm_description, approval_status, total_earnings, total_orders)
SELECT id,
  CASE
    WHEN full_name='Gurpreet Singh' THEN 'Gurpreet Dairy Farm'
    WHEN full_name='Lakshmi Venkat' THEN 'Lakshmi Goshala & Dairy'
  END,
  CASE
    WHEN full_name='Gurpreet Singh' THEN 'Amritsar, Punjab'
    WHEN full_name='Lakshmi Venkat' THEN 'Anand, Gujarat'
  END,
  CASE
    WHEN full_name='Gurpreet Singh' THEN 'Premium dairy farm with 200+ Holstein cows. Supplying fresh milk, ghee and paneer since 1998. FSSAI certified.'
    WHEN full_name='Lakshmi Venkat' THEN 'Traditional Gir cow dairy in Anand - the milk capital of India. Specializing in A2 milk and organic dairy products.'
  END,
  'APPROVED', 0.0, 0
FROM users WHERE email IN ('gurpreet.dairy@farmer.com', 'lakshmi.dairy@farmer.com');

-- ============================================
-- 15 DAIRY PRODUCTS
-- farmer_id for Gurpreet = (SELECT id FROM farmers WHERE farm_name='Gurpreet Dairy Farm')
-- farmer_id for Lakshmi  = (SELECT id FROM farmers WHERE farm_name='Lakshmi Goshala & Dairy')
-- ============================================

-- Gurpreet Singh Dairy Products (Punjab)
INSERT INTO products (farmer_id, name, category, description, price, unit_of_measure, available_quantity, status, average_rating, total_reviews, total_sold)
SELECT f.id,
  v.name, 'DAIRY', v.description, v.price, v.unit_of_measure, v.qty, 'ACTIVE', v.rating, v.reviews, v.sold
FROM farmers f
CROSS JOIN (
  SELECT 'Fresh Full Cream Milk' AS name,
    'Farm-fresh full cream milk from Holstein cows. Pasteurized and packed hygienically. Rich in calcium, protein and vitamins. Delivered fresh every morning. 3.5% fat content.' AS description,
    65.00 AS price, 'litre' AS unit_of_measure, 500 AS qty, 4.8 AS rating, 234 AS reviews, 1200 AS sold
  UNION ALL SELECT 'Pure Desi Ghee',
    'Traditionally churned pure desi ghee from cow milk. Made using the bilona method. Golden color, rich aroma. No additives. 1 kg jar. Ideal for cooking, tempering and Ayurvedic use.',
    650.00, 'kg', 150, 4.9, 312, 680
  UNION ALL SELECT 'Fresh Paneer',
    'Soft and fresh paneer made from full cream cow milk. High protein content. Perfect for paneer butter masala, palak paneer and tikka. Made fresh daily without preservatives.',
    280.00, 'kg', 100, 4.7, 189, 520
  UNION ALL SELECT 'Homemade Butter',
    'Creamy white butter churned from fresh cream. Unsalted, natural flavor. Rich in healthy fats. Perfect for spreading on rotis and parathas. Made fresh every morning.',
    180.00, 'kg', 80, 4.6, 145, 380
  UNION ALL SELECT 'Thick Curd (Dahi)',
    'Thick set curd made from full cream milk. Probiotic-rich, aids digestion. Perfect for raita, lassi and eating plain. Set in traditional clay pots for authentic flavor.',
    55.00, 'kg', 200, 4.7, 178, 890
  UNION ALL SELECT 'Fresh Cream',
    'Rich fresh cream with 35% fat content. Perfect for desserts, gravies and coffee. Made from pasteurized cow milk. No stabilizers or preservatives. Refrigerate after opening.',
    120.00, '200ml', 120, 4.5, 98, 340
  UNION ALL SELECT 'Lassi (Sweet)',
    'Refreshing sweet lassi made from thick curd and fresh cream. Traditional Punjab recipe. Chilled and ready to drink. Rich, creamy texture. Available in 500ml bottles.',
    45.00, '500ml', 300, 4.8, 267, 1100
  UNION ALL SELECT 'Khoya (Mawa)',
    'Solid reduced milk (khoya/mawa) for making Indian sweets. Made by slow-cooking full cream milk. Used for gulab jamun, barfi, halwa and pedha. Fresh batch daily.',
    320.00, 'kg', 60, 4.7, 134, 280
) v
WHERE f.farm_name = 'Gurpreet Dairy Farm';

-- Lakshmi Venkat Dairy Products (Gujarat - A2 Milk)
INSERT INTO products (farmer_id, name, category, description, price, unit_of_measure, available_quantity, status, average_rating, total_reviews, total_sold)
SELECT f.id,
  v.name, 'DAIRY', v.description, v.price, v.unit_of_measure, v.qty, 'ACTIVE', v.rating, v.reviews, v.sold
FROM farmers f
CROSS JOIN (
  SELECT 'A2 Gir Cow Milk' AS name,
    'Premium A2 beta-casein milk from indigenous Gir cows. Easier to digest than regular milk. Rich in Omega-3 and BCM-7 free. Sourced from free-grazing Gir cows in Gujarat. Boosts immunity.' AS description,
    95.00 AS price, 'litre' AS unit_of_measure, 300 AS qty, 4.9 AS rating, 289 AS reviews, 780 AS sold
  UNION ALL SELECT 'Organic A2 Ghee',
    'Premium A2 ghee made from Gir cow milk using traditional bilona method. Granular texture, nutty aroma. Rich in CLA and fat-soluble vitamins. Certified organic. 500ml glass jar.',
    950.00, '500ml', 80, 4.9, 345, 420
  UNION ALL SELECT 'Shrikhand',
    'Traditional Gujarati shrikhand made from hung curd. Sweetened with sugar and flavored with cardamom and saffron. Creamy, thick dessert. Served chilled. 400g pack.',
    120.00, '400g', 100, 4.8, 156, 380
  UNION ALL SELECT 'Buttermilk (Chaas)',
    'Refreshing spiced buttermilk made from fresh curd. Seasoned with cumin, ginger and curry leaves. Probiotic-rich, aids digestion. Perfect summer drink. 1 litre bottle.',
    35.00, 'litre', 400, 4.6, 198, 1200
  UNION ALL SELECT 'Cow Colostrum Milk',
    'Rare first-milk colostrum from Gir cows. Extremely rich in antibodies, growth factors and nutrients. Boosts immunity. Available only for 3 days after calving. Limited stock.',
    250.00, '250ml', 30, 4.9, 67, 95
  UNION ALL SELECT 'Paneer Tikka Ready Mix',
    'Fresh marinated paneer cubes ready for grilling or pan-frying. Made from A2 milk paneer. Marinated in yogurt, spices and herbs. Just grill and serve. 500g pack.',
    180.00, '500g', 80, 4.7, 112, 290
  UNION ALL SELECT 'Mishti Doi (Sweet Curd)',
    'Bengali-style sweet curd made from reduced milk and jaggery. Set in earthen pots for authentic flavor. Creamy, caramel-like sweetness. Traditional recipe. 300g pot.',
    85.00, '300g', 120, 4.8, 145, 420
) v
WHERE f.farm_name = 'Lakshmi Goshala & Dairy';

-- ============================================
-- PRODUCT IMAGES for all dairy products
-- ============================================
INSERT INTO product_images (product_id, image_url, is_primary)
SELECT p.id,
  CASE p.name
    WHEN 'Fresh Full Cream Milk'     THEN 'https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600'
    WHEN 'Pure Desi Ghee'            THEN 'https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
    WHEN 'Fresh Paneer'              THEN 'https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
    WHEN 'Homemade Butter'           THEN 'https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?w=600'
    WHEN 'Thick Curd (Dahi)'         THEN 'https://images.unsplash.com/photo-1488477181946-6428a0291777?w=600'
    WHEN 'Fresh Cream'               THEN 'https://images.unsplash.com/photo-1563636619-e9143da7973b?w=600'
    WHEN 'Lassi (Sweet)'             THEN 'https://images.unsplash.com/photo-1571091718767-18b5b1457add?w=600'
    WHEN 'Khoya (Mawa)'              THEN 'https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
    WHEN 'A2 Gir Cow Milk'           THEN 'https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600'
    WHEN 'Organic A2 Ghee'           THEN 'https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
    WHEN 'Shrikhand'                 THEN 'https://images.unsplash.com/photo-1488477181946-6428a0291777?w=600'
    WHEN 'Buttermilk (Chaas)'        THEN 'https://images.unsplash.com/photo-1571091718767-18b5b1457add?w=600'
    WHEN 'Cow Colostrum Milk'        THEN 'https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600'
    WHEN 'Paneer Tikka Ready Mix'    THEN 'https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
    WHEN 'Mishti Doi (Sweet Curd)'   THEN 'https://images.unsplash.com/photo-1488477181946-6428a0291777?w=600'
    ELSE 'https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600'
  END,
  TRUE
FROM products p
WHERE p.category = 'DAIRY'
  AND p.id NOT IN (SELECT DISTINCT product_id FROM product_images);
