-- ============================================
-- AgriLink Sample Data
-- ============================================
USE agrilink_db;

-- Admin User (password: Admin@1234)
INSERT INTO users (full_name, email, password, phone, role, status) VALUES
('Admin User', 'admin@agrilink.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9000000000', 'ADMIN', 'ACTIVE');

-- Sample Farmers (password: Farmer@1234)
INSERT INTO users (full_name, email, password, phone, role, status) VALUES
('Rajesh Kumar', 'rajesh@farmer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9876543210', 'FARMER', 'ACTIVE'),
('Priya Sharma', 'priya@farmer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9876543211', 'FARMER', 'ACTIVE'),
('Suresh Patel', 'suresh@farmer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9876543212', 'FARMER', 'ACTIVE');

-- Sample Buyers (password: Buyer@1234)
INSERT INTO users (full_name, email, password, phone, role, status) VALUES
('Amit Singh', 'amit@buyer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123456789', 'BUYER', 'ACTIVE'),
('Neha Gupta', 'neha@buyer.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj4J/HS.iK8i', '9123456790', 'BUYER', 'ACTIVE');

-- Farmer Profiles
INSERT INTO farmers (user_id, farm_name, location, farm_description, approval_status) VALUES
(2, 'Kumar Organic Farm', 'Punjab, India', 'Organic wheat and vegetable farm with 20 years experience', 'APPROVED'),
(3, 'Priya Green Gardens', 'Maharashtra, India', 'Fresh fruits and vegetables grown naturally', 'APPROVED'),
(4, 'Patel Agro Farm', 'Gujarat, India', 'Specializing in grains and seeds', 'APPROVED');

-- Buyer Profiles
INSERT INTO buyers (user_id, delivery_address, city, state, pincode) VALUES
(5, '123 Main Street, Sector 15', 'Delhi', 'Delhi', '110001'),
(6, '456 Park Avenue, Koramangala', 'Bangalore', 'Karnataka', '560034');

-- Sample Products
INSERT INTO products (farmer_id, name, category, description, price, unit_of_measure, available_quantity, status, average_rating) VALUES
(1, 'Punjab Organic Wheat', 'GRAIN', 'Premium organic wheat grown in Punjab, ideal for roti and baking.', 48.00, 'kg', 400, 'ACTIVE', 4.7),
(1, 'Fresh Spinach Greens', 'VEGETABLE', 'Tender spinach harvested daily from nutrient-rich soil.', 28.00, 'bunch', 220, 'ACTIVE', 4.5),
(1, 'Farm-fresh Paneer', 'DAIRY', 'Soft paneer prepared from fresh whole milk using traditional methods.', 220.00, 'kg', 120, 'ACTIVE', 4.8),
(1, 'Organic Cow Milk', 'DAIRY', 'Pure cow milk sourced from grass-fed cows and delivered fresh.', 68.00, 'liter', 180, 'ACTIVE', 4.6),
(1, 'Fresh Coriander Leaves', 'VEGETABLE', 'Aromatic coriander leaves perfect for garnishes and chutneys.', 20.00, 'bunch', 150, 'ACTIVE', 4.4),
(1, 'Fresh Sweet Potatoes', 'VEGETABLE', 'Naturally sweet and nutrient-rich sweet potatoes.', 55.00, 'kg', 140, 'ACTIVE', 4.4),
(1, 'Chikoo (Sapodilla)', 'FRUIT', 'Sweet chikoo fruit, perfect for desserts and smoothies.', 180.00, 'kg', 100, 'ACTIVE', 4.2),
(1, 'Organic Brown Mustard', 'SEED', 'Brown mustard seeds for pickles and tempering, straight from the farm.', 95.00, 'kg', 110, 'ACTIVE', 4.5),
(1, 'Fresh Beetroot Bunch', 'VEGETABLE', 'Sweet and earthy beetroot perfect for salads and juices.', 38.00, 'kg', 160, 'ACTIVE', 4.3),
(1, 'Organic Whole Spices Set', 'SPICE', 'A curated set of premium whole spices for traditional cooking.', 320.00, 'packet', 95, 'ACTIVE', 4.8),
(1, 'Fresh Mint Leaves', 'VEGETABLE', 'Cool mint leaves for chutneys, teas, and refreshing dishes.', 22.00, 'bunch', 200, 'ACTIVE', 4.5),
(1, 'Sunflower Seeds', 'SEED', 'High-quality sunflower seeds good for snacking and health blends.', 120.00, 'kg', 95, 'ACTIVE', 4.4),
(1, 'Fresh Broccoli', 'VEGETABLE', 'Crunchy fresh broccoli heads harvested early morning.', 140.00, 'kg', 75, 'ACTIVE', 4.6),
(1, 'Organic Red Lentils', 'GRAIN', 'Premium red lentils for dal with clean, natural flavor.', 130.00, 'kg', 230, 'ACTIVE', 4.7),
(1, 'Organic Almonds', 'ORGANIC', 'Natural almonds harvested with care for healthy snacking.', 750.00, 'kg', 60, 'ACTIVE', 4.9),
(2, 'Alphonso Mangoes', 'FRUIT', 'Premium Alphonso mangoes from Ratnagiri, sweet, juicy, and aromatic.', 360.00, 'dozen', 90, 'ACTIVE', 4.9),
(2, 'Red Ripe Tomatoes', 'VEGETABLE', 'Juicy red tomatoes ideal for curries and salads.', 26.00, 'kg', 260, 'ACTIVE', 4.3),
(2, 'Turmeric Powder', 'SPICE', 'Fresh turmeric powder with high curcumin content for health and flavor.', 210.00, 'kg', 85, 'ACTIVE', 4.7),
(2, 'Ginger Root', 'SPICE', 'Aromatic ginger root for cooking and immunity-boosting teas.', 110.00, 'kg', 105, 'ACTIVE', 4.5),
(2, 'Sweet Bananas', 'FRUIT', 'Ripe bananas sourced from local farms, rich in potassium.', 42.00, 'dozen', 220, 'ACTIVE', 4.3),
(2, 'Green Chillies', 'VEGETABLE', 'Fresh green chillies for spicy curries and pickles.', 30.00, 'kg', 160, 'ACTIVE', 4.1),
(2, 'Organic Fenugreek Leaves', 'VEGETABLE', 'Fresh fenugreek leaves for methi dishes and seasoning.', 35.00, 'bunch', 130, 'ACTIVE', 4.3),
(2, 'Fresh Ginger Paste', 'SPICE', 'Ready-to-use fresh ginger paste for quick cooking.', 170.00, 'jar', 75, 'ACTIVE', 4.6),
(2, 'Organic Cashews', 'ORGANIC', 'Premium cashews picked and packed directly from the farm.', 780.00, 'kg', 55, 'ACTIVE', 4.8),
(2, 'Fresh Curry Leaves', 'VEGETABLE', 'Fresh curry leaves for authentic South Indian flavor.', 18.00, 'bunch', 170, 'ACTIVE', 4.4),
(2, 'Organic Papaya', 'FRUIT', 'Sweet organic papayas perfect for breakfast and smoothies.', 90.00, 'kg', 120, 'ACTIVE', 4.5),
(2, 'Fresh Sweet Corn', 'VEGETABLE', 'Sweet corn cobs harvested at peak sweetness.', 95.00, 'kg', 100, 'ACTIVE', 4.4),
(2, 'Organic Peanut Butter', 'ORGANIC', 'Creamy peanut butter made from organic peanuts.', 250.00, 'jar', 80, 'ACTIVE', 4.7),
(2, 'Fresh Carrot Bundle', 'VEGETABLE', 'Crunchy carrots great for salads, juices, and cooking.', 38.00, 'kg', 210, 'ACTIVE', 4.4),
(2, 'Fresh Lemon Zest', 'FRUIT', 'Tangy lemons perfect for drinks and seasoning.', 25.00, 'kg', 180, 'ACTIVE', 4.3),
(3, 'Basmati Rice', 'GRAIN', 'Aromatic long-grain basmati rice, perfect for biryani and pulao.', 125.00, 'kg', 360, 'ACTIVE', 4.8),
(3, 'Mustard Seeds', 'SEED', 'Premium yellow mustard seeds for cooking and oil extraction.', 85.00, 'kg', 140, 'ACTIVE', 4.4),
(3, 'Masoor Dal', 'GRAIN', 'High-quality red lentils grown using natural farming methods.', 120.00, 'kg', 200, 'ACTIVE', 4.6),
(3, 'Cumin Seeds (Jeera)', 'SPICE', 'Aromatic cumin seeds ideal for tempering and spice blends.', 190.00, 'kg', 90, 'ACTIVE', 4.5),
(3, 'Organic Honey', 'ORGANIC', 'Raw organic honey harvested from wildflower nectar.', 280.00, 'kg', 70, 'ACTIVE', 4.9),
(3, 'Saffron Powder', 'SPICE', 'Premium saffron threads for high-end Indian sweets and biryani.', 1800.00, 'gram', 25, 'ACTIVE', 4.9),
(3, 'Organic Gram Flour', 'GRAIN', 'Fresh besan made from organic chickpeas for pakoras and sweets.', 95.00, 'kg', 150, 'ACTIVE', 4.6),
(3, 'Organic Green Tea', 'ORGANIC', 'Loose leaf green tea with natural freshness and antioxidants.', 420.00, 'packet', 65, 'ACTIVE', 4.7),
(3, 'Fresh Cauliflower', 'VEGETABLE', 'Fresh cauliflower heads for vegetable dishes and curries.', 75.00, 'piece', 110, 'ACTIVE', 4.5),
(3, 'Organic Peanuts', 'ORGANIC', 'Shelled organic peanuts for snacking and cooking.', 160.00, 'kg', 130, 'ACTIVE', 4.6),
(3, 'Fresh Cabbage', 'VEGETABLE', 'Crunchy cabbage heads ideal for salads and stir-fries.', 35.00, 'kg', 170, 'ACTIVE', 4.3),
(3, 'Raw Jaggery Blocks', 'OTHER', 'Natural jaggery blocks made from sugarcane juice.', 125.00, 'kg', 90, 'ACTIVE', 4.7),
(3, 'Organic Garlic Cloves', 'VEGETABLE', 'Fresh garlic cloves grown without harmful chemicals.', 120.00, 'kg', 140, 'ACTIVE', 4.5),
(3, 'Chili Powder', 'SPICE', 'Red chili powder made from fresh Indian chillies.', 170.00, 'kg', 100, 'ACTIVE', 4.6),
(3, 'Fresh Apples', 'FRUIT', 'Crunchy apples from local orchards, perfect for snacking.', 220.00, 'kg', 95, 'ACTIVE', 4.4),
(3, 'Organic Coconut Oil', 'ORGANIC', 'Cold-pressed coconut oil for cooking and skin care.', 450.00, 'liter', 60, 'ACTIVE', 4.8),
(3, 'Fresh Grapes', 'FRUIT', 'Sweet table grapes direct from the vineyard.', 140.00, 'kg', 80, 'ACTIVE', 4.3),
(1, 'Organic Sesame Seeds', 'SEED', 'Roasted sesame seeds with rich nutty flavor.', 220.00, 'kg', 90, 'ACTIVE', 4.5),
(2, 'Fresh Avocado', 'FRUIT', 'Creamy avocados from sustainable farms.', 180.00, 'piece', 95, 'ACTIVE', 4.6),
(3, 'Fresh Red Onions', 'VEGETABLE', 'Sweet red onions for salads and cooking.', 45.00, 'kg', 190, 'ACTIVE', 4.2),
(2, 'Organic Spinach Bunch', 'VEGETABLE', 'Organic spinach leaves for healthy meals.', 25.00, 'bunch', 170, 'ACTIVE', 4.5),
(1, 'Fresh Bottle Gourd', 'VEGETABLE', 'Soft, tender bottle gourd for everyday cooking.', 32.00, 'kg', 175, 'ACTIVE', 4.4);

-- Product Images for sample products
INSERT INTO product_images (product_id, image_url, is_primary) VALUES
(1, '/uploads/punjab-organic-wheat.svg', TRUE),
(2, '/uploads/fresh-spinach-greens.svg', TRUE),
(3, '/uploads/farm-fresh-paneer.svg', TRUE),
(4, '/uploads/organic-cow-milk.svg', TRUE),
(5, '/uploads/fresh-coriander-leaves.svg', TRUE),
(6, '/uploads/fresh-sweet-potatoes.svg', TRUE),
(7, '/uploads/chikoo-sapodilla.svg', TRUE),
(8, '/uploads/organic-brown-mustard.svg', TRUE),
(9, '/uploads/fresh-beetroot-bunch.svg', TRUE),
(10, '/uploads/organic-whole-spices-set.svg', TRUE),
(11, '/uploads/fresh-mint-leaves.svg', TRUE),
(12, '/uploads/sunflower-seeds.svg', TRUE),
(13, '/uploads/fresh-broccoli.svg', TRUE),
(14, '/uploads/organic-red-lentils.svg', TRUE),
(15, '/uploads/organic-almonds.svg', TRUE),
(16, '/uploads/alphonso-mangoes.svg', TRUE),
(17, '/uploads/red-ripe-tomatoes.svg', TRUE),
(18, '/uploads/turmeric-powder.svg', TRUE),
(19, '/uploads/ginger-root.svg', TRUE),
(20, '/uploads/sweet-bananas.svg', TRUE),
(21, '/uploads/green-chillies.svg', TRUE),
(22, '/uploads/organic-fenugreek-leaves.svg', TRUE),
(23, '/uploads/fresh-ginger-paste.svg', TRUE),
(24, '/uploads/organic-cashews.svg', TRUE),
(25, '/uploads/fresh-curry-leaves.svg', TRUE),
(26, '/uploads/organic-papaya.svg', TRUE),
(27, '/uploads/fresh-sweet-corn.svg', TRUE),
(28, '/uploads/organic-peanut-butter.svg', TRUE),
(29, '/uploads/fresh-carrot-bundle.svg', TRUE),
(30, '/uploads/fresh-lemon-zest.svg', TRUE),
(31, '/uploads/basmati-rice.svg', TRUE),
(32, '/uploads/mustard-seeds.svg', TRUE),
(33, '/uploads/masoor-dal.svg', TRUE),
(34, '/uploads/cumin-seeds-jeera.svg', TRUE),
(35, '/uploads/organic-honey.svg', TRUE),
(36, '/uploads/saffron-powder.svg', TRUE),
(37, '/uploads/organic-gram-flour.svg', TRUE),
(38, '/uploads/organic-green-tea.svg', TRUE),
(39, '/uploads/fresh-cauliflower.svg', TRUE),
(40, '/uploads/organic-peanuts.svg', TRUE),
(41, '/uploads/fresh-cabbage.svg', TRUE),
(42, '/uploads/raw-jaggery-blocks.svg', TRUE),
(43, '/uploads/organic-garlic-cloves.svg', TRUE),
(44, '/uploads/chili-powder.svg', TRUE),
(45, '/uploads/fresh-apples.svg', TRUE),
(46, '/uploads/organic-coconut-oil.svg', TRUE),
(47, '/uploads/fresh-grapes.svg', TRUE),
(48, '/uploads/organic-sesame-seeds.svg', TRUE),
(49, '/uploads/fresh-avocado.svg', TRUE),
(50, '/uploads/fresh-red-onions.svg', TRUE),
(51, '/uploads/organic-spinach-bunch.svg', TRUE),
(52, '/uploads/fresh-bottle-gourd.svg', TRUE);
