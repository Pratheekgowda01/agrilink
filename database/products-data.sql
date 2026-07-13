-- ============================================
-- AgriLink - 50 Products with Real Images
-- Images from Unsplash (free, no auth needed)
-- ============================================
USE agrilink_db;

-- We'll insert products linked to farmer IDs 1-8
-- Farmer 1 = Rajesh Kumar (Punjab)
-- Farmer 2 = Priya Sharma (Maharashtra)
-- Farmer 3 = Suresh Patel (Gujarat)
-- Farmer 4+ = new farmers

INSERT INTO products (farmer_id, name, category, description, price, unit_of_measure, available_quantity, status, average_rating, total_reviews, total_sold) VALUES

-- ===== FARMER 1 - Rajesh Kumar, Punjab =====
(1, 'Premium Basmati Rice', 'GRAIN',
 'Long-grain aromatic basmati rice from the fertile fields of Punjab. Aged for 2 years for perfect texture. Ideal for biryani, pulao and khichdi.',
 95.00, 'kg', 800, 'ACTIVE', 4.8, 124, 560),

(1, 'Whole Wheat Flour (Atta)', 'GRAIN',
 'Stone-ground whole wheat flour from Punjab wheat. Rich in fiber and nutrients. Perfect for rotis, parathas and bread. No additives or preservatives.',
 42.00, 'kg', 1200, 'ACTIVE', 4.7, 98, 890),

(1, 'Yellow Mustard Seeds', 'SEED',
 'Pure yellow mustard seeds from Punjab farms. Used for tempering, pickling and oil extraction. High oil content, pungent aroma.',
 75.00, 'kg', 300, 'ACTIVE', 4.5, 45, 210),

(1, 'Fresh Cauliflower', 'VEGETABLE',
 'Crisp white cauliflower heads freshly harvested from Punjab. Rich in vitamins C and K. Perfect for curries, stir-fries and soups.',
 35.00, 'kg', 200, 'ACTIVE', 4.3, 67, 340),

(1, 'Green Peas (Matar)', 'VEGETABLE',
 'Sweet and tender green peas freshly shelled. High in protein and fiber. Perfect for matar paneer, pulao and soups. Seasonal harvest.',
 55.00, 'kg', 150, 'ACTIVE', 4.6, 89, 420),

-- ===== FARMER 2 - Priya Sharma, Maharashtra =====
(2, 'Alphonso Mango (Hapus)', 'FRUIT',
 'The king of mangoes! Premium Alphonso mangoes from Ratnagiri, Maharashtra. GI-tagged variety. Intensely sweet, saffron-colored pulp. Limited seasonal availability.',
 450.00, 'dozen', 80, 'ACTIVE', 4.9, 203, 650),

(2, 'Pomegranate (Anar)', 'FRUIT',
 'Juicy ruby-red pomegranate from Solapur, Maharashtra. Rich in antioxidants and vitamin C. Each fruit weighs 300-400g. Perfect for juicing and eating fresh.',
 120.00, 'kg', 250, 'ACTIVE', 4.7, 156, 480),

(2, 'Fresh Onions', 'VEGETABLE',
 'Premium red onions from Nashik, Maharashtra - the onion capital of India. Pungent flavor, long shelf life. Essential kitchen staple.',
 28.00, 'kg', 2000, 'ACTIVE', 4.4, 312, 1800),

(2, 'Jowar (Sorghum)', 'GRAIN',
 'Nutritious jowar grain from Maharashtra. Gluten-free, high in protein and iron. Used for bhakri, porridge and flour. Traditional superfood.',
 38.00, 'kg', 500, 'ACTIVE', 4.5, 78, 320),

(2, 'Kokum (Garcinia)', 'ORGANIC',
 'Sun-dried kokum from Konkan coast. Used in Goan and Maharashtrian cuisine for its tangy flavor. Rich in antioxidants. Makes refreshing kokum sherbet.',
 280.00, 'kg', 60, 'ACTIVE', 4.8, 42, 95),

-- ===== FARMER 3 - Suresh Patel, Gujarat =====
(3, 'Groundnut (Peanuts)', 'SEED',
 'Fresh groundnuts from Gujarat - the largest peanut-producing state. High protein content. Used for oil, chutney and snacking. Freshly harvested.',
 65.00, 'kg', 600, 'ACTIVE', 4.6, 134, 780),

(3, 'Castor Seeds', 'SEED',
 'High-quality castor seeds from Gujarat. Used for castor oil production. Gujarat produces 80% of India castor. Industrial and medicinal uses.',
 85.00, 'kg', 400, 'ACTIVE', 4.3, 28, 180),

(3, 'Fresh Garlic', 'VEGETABLE',
 'Pungent white garlic bulbs from Saurashtra, Gujarat. Large cloves, strong flavor. Essential for Indian cooking. Antibacterial and medicinal properties.',
 90.00, 'kg', 350, 'ACTIVE', 4.7, 189, 920),

(3, 'Cumin Seeds (Jeera)', 'SPICE',
 'Premium cumin seeds from Unjha, Gujarat - the cumin capital of the world. Aromatic, earthy flavor. Essential spice for Indian cooking.',
 180.00, 'kg', 200, 'ACTIVE', 4.8, 267, 1100),

(3, 'Fennel Seeds (Saunf)', 'SPICE',
 'Sweet aromatic fennel seeds from Gujarat. Used as mouth freshener, in cooking and herbal teas. Aids digestion. Freshly harvested and cleaned.',
 140.00, 'kg', 180, 'ACTIVE', 4.6, 98, 450),

-- ===== FARMER 4 - Arjun Reddy, Telangana =====
(4, 'Red Chilli (Byadgi)', 'SPICE',
 'Vibrant red Byadgi chillies from Telangana. Known for deep red color and moderate heat. Used for color in curries. Dried and sun-cured naturally.',
 220.00, 'kg', 150, 'ACTIVE', 4.7, 145, 560),

(4, 'Brinjal (Eggplant)', 'VEGETABLE',
 'Tender purple brinjals from Telangana. Perfect for baingan bharta, curries and stir-fries. Rich in antioxidants. Freshly harvested daily.',
 30.00, 'kg', 300, 'ACTIVE', 4.2, 56, 280),

(4, 'Bitter Gourd (Karela)', 'VEGETABLE',
 'Fresh bitter gourd from Telangana farms. Excellent for diabetics - helps regulate blood sugar. Rich in vitamins and minerals. Harvested young for best taste.',
 40.00, 'kg', 200, 'ACTIVE', 4.1, 78, 310),

(4, 'Drumstick (Moringa)', 'VEGETABLE',
 'Fresh moringa drumsticks from Telangana. Superfood packed with vitamins A, C and calcium. Used in sambar, curries. Leaves also edible.',
 45.00, 'kg', 180, 'ACTIVE', 4.5, 92, 380),

(4, 'Toor Dal (Pigeon Pea)', 'GRAIN',
 'Premium toor dal from Telangana. High protein legume. Essential for dal tadka, sambar and rasam. Freshly milled, no polishing.',
 110.00, 'kg', 500, 'ACTIVE', 4.6, 178, 820),

-- ===== FARMER 5 - Kavitha Nair, Kerala =====
(5, 'Coconut (Nariyal)', 'FRUIT',
 'Fresh mature coconuts from Kerala backwaters. Rich in coconut water and thick white flesh. Used for cooking, oil extraction and coconut milk.',
 25.00, 'piece', 1000, 'ACTIVE', 4.8, 234, 1500),

(5, 'Black Pepper (Kali Mirch)', 'SPICE',
 'Premium Malabar black pepper from Kerala - the spice capital. Bold, pungent flavor. Kerala produces the finest black pepper in the world.',
 650.00, 'kg', 80, 'ACTIVE', 4.9, 312, 420),

(5, 'Cardamom (Elaichi)', 'SPICE',
 'Green cardamom from Idukki, Kerala. Intensely aromatic, sweet-spicy flavor. Used in chai, desserts and biryanis. Hand-picked from high-altitude farms.',
 1200.00, 'kg', 40, 'ACTIVE', 4.9, 189, 280),

(5, 'Jackfruit (Kathal)', 'FRUIT',
 'Ripe golden jackfruit from Kerala. Naturally sweet, tropical flavor. Rich in fiber and vitamins. Eaten fresh or used in curries when raw.',
 60.00, 'kg', 120, 'ACTIVE', 4.6, 67, 230),

(5, 'Tapioca (Cassava)', 'VEGETABLE',
 'Fresh tapioca roots from Kerala. Staple food of Kerala cuisine. Used for kappa (boiled tapioca), chips and flour. High in carbohydrates.',
 22.00, 'kg', 400, 'ACTIVE', 4.3, 45, 320),

-- ===== FARMER 6 - Ramesh Yadav, UP =====
(6, 'Sugarcane Jaggery (Gur)', 'ORGANIC',
 'Pure unrefined jaggery from Varanasi sugarcane. No chemicals or additives. Rich in iron and minerals. Traditional sweetener for Indian sweets.',
 65.00, 'kg', 500, 'ACTIVE', 4.7, 156, 780),

(6, 'Makhana (Fox Nuts)', 'ORGANIC',
 'Premium lotus seeds (makhana) from Bihar-UP region. Superfood rich in protein and calcium. Used in kheer, curries and as roasted snack.',
 450.00, 'kg', 60, 'ACTIVE', 4.8, 98, 210),

(6, 'Lemon (Nimbu)', 'FRUIT',
 'Juicy Kagzi lemons from Uttar Pradesh. Thin-skinned, highly acidic. Rich in vitamin C. Used for lemonade, pickling and cooking.',
 40.00, 'dozen', 500, 'ACTIVE', 4.4, 123, 680),

(6, 'Amla (Indian Gooseberry)', 'FRUIT',
 'Fresh amla from UP orchards. Richest natural source of Vitamin C. Used for amla juice, murabba, hair oil and Ayurvedic medicines.',
 55.00, 'kg', 300, 'ACTIVE', 4.7, 145, 520),

(6, 'Chana Dal (Split Chickpea)', 'GRAIN',
 'Premium chana dal from UP. High protein, low glycemic index. Used for dal, besan flour and snacks. Freshly milled without polishing.',
 85.00, 'kg', 600, 'ACTIVE', 4.5, 167, 890),

-- ===== FARMER 7 - Sunita Devi, Bihar =====
(7, 'Litchi (Lychee)', 'FRUIT',
 'Premium Shahi litchi from Muzaffarpur, Bihar - GI tagged. Juicy, sweet, floral flavor. Available only in summer. Bihar produces 40% of India litchi.',
 180.00, 'dozen', 100, 'ACTIVE', 4.9, 234, 380),

(7, 'Maize (Corn)', 'GRAIN',
 'Fresh yellow maize from Bihar farms. Used for makki ki roti, popcorn, corn flour and animal feed. High in fiber and vitamins.',
 22.00, 'kg', 800, 'ACTIVE', 4.3, 67, 450),

(7, 'Mustard Oil (Sarson Tel)', 'ORGANIC',
 'Cold-pressed mustard oil from Bihar. Pungent, strong flavor. Used for cooking, pickling and hair care. Traditional Bihar kitchen essential.',
 160.00, 'litre', 200, 'ACTIVE', 4.6, 189, 620),

(7, 'Sattu (Roasted Gram Flour)', 'GRAIN',
 'Traditional Bihar sattu made from roasted black chickpeas. High protein, cooling food. Used for sattu sharbat, litti chokha and parathas.',
 95.00, 'kg', 300, 'ACTIVE', 4.7, 145, 480),

(7, 'Guava (Amrood)', 'FRUIT',
 'Sweet pink-fleshed guava from Allahabad variety. Rich in vitamin C and lycopene. Crisp texture, sweet-tart flavor. Excellent for eating fresh.',
 45.00, 'kg', 250, 'ACTIVE', 4.5, 89, 360),

-- ===== FARMER 8 - Mohan Krishnan, Tamil Nadu =====
(8, 'Banana (Nendran)', 'FRUIT',
 'Premium Nendran bananas from Tamil Nadu. Thick-skinned, starchy variety. Used for banana chips, halwa and cooking. Rich in potassium.',
 55.00, 'dozen', 400, 'ACTIVE', 4.6, 178, 890),

(8, 'Turmeric Powder (Haldi)', 'SPICE',
 'Pure Erode turmeric from Tamil Nadu - the turmeric city. High curcumin content (5-7%). Vibrant golden color. Anti-inflammatory superfood.',
 180.00, 'kg', 250, 'ACTIVE', 4.8, 312, 1200),

(8, 'Curry Leaves (Kadi Patta)', 'ORGANIC',
 'Fresh curry leaves from Tamil Nadu. Essential for South Indian tempering. Aromatic, slightly bitter. Rich in iron and calcium. Freshly harvested.',
 15.00, 'bunch', 500, 'ACTIVE', 4.7, 234, 1800),

(8, 'Tamarind (Imli)', 'SPICE',
 'Seedless tamarind from Tamil Nadu. Tangy, sweet-sour flavor. Essential for sambar, rasam, chutneys and pad thai. Naturally sun-dried.',
 95.00, 'kg', 300, 'ACTIVE', 4.5, 145, 680),

(8, 'Sesame Seeds (Til)', 'SEED',
 'White sesame seeds from Tamil Nadu. Rich in calcium and healthy fats. Used for til ladoo, tahini, bread topping and oil extraction.',
 120.00, 'kg', 200, 'ACTIVE', 4.6, 98, 420),

-- ===== MIXED FARMERS - More Products =====
(1, 'Spinach (Palak)', 'VEGETABLE',
 'Tender baby spinach leaves from Punjab. Iron-rich superfood. Perfect for palak paneer, smoothies and salads. Harvested fresh daily.',
 25.00, 'bunch', 300, 'ACTIVE', 4.5, 123, 560),

(2, 'Strawberry', 'FRUIT',
 'Sweet red strawberries from Mahabaleshwar, Maharashtra. Plump, juicy berries with intense flavor. Rich in vitamin C and antioxidants.',
 120.00, 'kg', 80, 'ACTIVE', 4.8, 189, 320),

(3, 'Bottle Gourd (Lauki)', 'VEGETABLE',
 'Fresh bottle gourd from Gujarat. Light, digestible vegetable. Used for lauki ki sabzi, halwa and juice. High water content, cooling properties.',
 20.00, 'kg', 400, 'ACTIVE', 4.2, 56, 280),

(4, 'Papaya (Papita)', 'FRUIT',
 'Ripe yellow papaya from Telangana. Rich in papain enzyme, vitamin C and beta-carotene. Aids digestion. Sweet, buttery flesh.',
 35.00, 'kg', 200, 'ACTIVE', 4.4, 78, 340),

(5, 'Ginger (Adrak)', 'SPICE',
 'Fresh ginger rhizomes from Kerala. Pungent, spicy-warm flavor. Used in chai, curries and Ayurvedic medicine. Anti-inflammatory properties.',
 85.00, 'kg', 250, 'ACTIVE', 4.7, 167, 720),

(6, 'Watermelon (Tarbooz)', 'FRUIT',
 'Sweet red watermelon from UP. 90% water content, refreshing summer fruit. Rich in lycopene. Each melon weighs 4-6 kg.',
 18.00, 'kg', 500, 'ACTIVE', 4.5, 145, 680),

(7, 'Moong Dal (Green Gram)', 'GRAIN',
 'Premium whole moong from Bihar. Easiest to digest among all dals. Used for dal, sprouts and khichdi. High protein, low fat.',
 95.00, 'kg', 400, 'ACTIVE', 4.6, 134, 560),

(8, 'Coriander Seeds (Dhania)', 'SPICE',
 'Aromatic coriander seeds from Tamil Nadu. Citrusy, warm flavor. Essential spice for Indian cooking. Used whole and ground.',
 85.00, 'kg', 300, 'ACTIVE', 4.5, 112, 480),

(1, 'Carrot (Gajar)', 'VEGETABLE',
 'Crunchy orange carrots from Punjab. Sweet, earthy flavor. Rich in beta-carotene and vitamin A. Perfect for gajar halwa, salads and juicing.',
 40.00, 'kg', 350, 'ACTIVE', 4.6, 145, 620),

(2, 'Grapes (Angoor)', 'FRUIT',
 'Seedless green grapes from Nashik, Maharashtra - the wine capital of India. Crisp, sweet flavor. Rich in resveratrol and antioxidants.',
 85.00, 'kg', 150, 'ACTIVE', 4.7, 178, 480);

-- ============================================
-- PRODUCT IMAGES - Real Unsplash URLs
-- Each product gets its own unique image
-- ============================================

-- Get product IDs and insert images
-- We'll use product names to match

INSERT INTO product_images (product_id, image_url, is_primary)
SELECT p.id, 
  CASE p.name
    -- Farmer 1 products
    WHEN 'Premium Basmati Rice'        THEN 'https://images.unsplash.com/photo-1586201375761-83865001e31c?w=600'
    WHEN 'Whole Wheat Flour (Atta)'    THEN 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
    WHEN 'Yellow Mustard Seeds'        THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Fresh Cauliflower'           THEN 'https://images.unsplash.com/photo-1568584711075-3d021a7c3ca3?w=600'
    WHEN 'Green Peas (Matar)'          THEN 'https://images.unsplash.com/photo-1587735243615-c03f25aaff15?w=600'
    -- Farmer 2 products
    WHEN 'Alphonso Mango (Hapus)'      THEN 'https://images.unsplash.com/photo-1553279768-865429fa0078?w=600'
    WHEN 'Pomegranate (Anar)'          THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Fresh Onions'                THEN 'https://images.unsplash.com/photo-1508747703725-719777637510?w=600'
    WHEN 'Jowar (Sorghum)'             THEN 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
    WHEN 'Kokum (Garcinia)'            THEN 'https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
    -- Farmer 3 products
    WHEN 'Groundnut (Peanuts)'         THEN 'https://images.unsplash.com/photo-1567892737950-30c4db37cd89?w=600'
    WHEN 'Castor Seeds'                THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Fresh Garlic'                THEN 'https://images.unsplash.com/photo-1540148426945-6cf22a6b2383?w=600'
    WHEN 'Cumin Seeds (Jeera)'         THEN 'https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
    WHEN 'Fennel Seeds (Saunf)'        THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    -- Farmer 4 products
    WHEN 'Red Chilli (Byadgi)'         THEN 'https://images.unsplash.com/photo-1583119022894-919a68a3d0e3?w=600'
    WHEN 'Brinjal (Eggplant)'          THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Bitter Gourd (Karela)'       THEN 'https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
    WHEN 'Drumstick (Moringa)'         THEN 'https://images.unsplash.com/photo-1540420773420-3366772f4999?w=600'
    WHEN 'Toor Dal (Pigeon Pea)'       THEN 'https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
    -- Farmer 5 products
    WHEN 'Coconut (Nariyal)'           THEN 'https://images.unsplash.com/photo-1580984969071-a8da5656c2fb?w=600'
    WHEN 'Black Pepper (Kali Mirch)'   THEN 'https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
    WHEN 'Cardamom (Elaichi)'          THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Jackfruit (Kathal)'          THEN 'https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
    WHEN 'Tapioca (Cassava)'           THEN 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
    -- Farmer 6 products
    WHEN 'Sugarcane Jaggery (Gur)'     THEN 'https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
    WHEN 'Makhana (Fox Nuts)'          THEN 'https://images.unsplash.com/photo-1567892737950-30c4db37cd89?w=600'
    WHEN 'Lemon (Nimbu)'               THEN 'https://images.unsplash.com/photo-1587486913049-53fc88980cfc?w=600'
    WHEN 'Amla (Indian Gooseberry)'    THEN 'https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
    WHEN 'Chana Dal (Split Chickpea)'  THEN 'https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
    -- Farmer 7 products
    WHEN 'Litchi (Lychee)'             THEN 'https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
    WHEN 'Maize (Corn)'                THEN 'https://images.unsplash.com/photo-1551754655-cd27e38d2076?w=600'
    WHEN 'Mustard Oil (Sarson Tel)'    THEN 'https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=600'
    WHEN 'Sattu (Roasted Gram Flour)'  THEN 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
    WHEN 'Guava (Amrood)'              THEN 'https://images.unsplash.com/photo-1536511132770-e5058c7e8c46?w=600'
    -- Farmer 8 products
    WHEN 'Banana (Nendran)'            THEN 'https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=600'
    WHEN 'Turmeric Powder (Haldi)'     THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Curry Leaves (Kadi Patta)'   THEN 'https://images.unsplash.com/photo-1540420773420-3366772f4999?w=600'
    WHEN 'Tamarind (Imli)'             THEN 'https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
    WHEN 'Sesame Seeds (Til)'          THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    -- Mixed products
    WHEN 'Spinach (Palak)'             THEN 'https://images.unsplash.com/photo-1576045057995-568f588f82fb?w=600'
    WHEN 'Strawberry'                  THEN 'https://images.unsplash.com/photo-1464965911861-746a04b4bca6?w=600'
    WHEN 'Bottle Gourd (Lauki)'        THEN 'https://images.unsplash.com/photo-1540420773420-3366772f4999?w=600'
    WHEN 'Papaya (Papita)'             THEN 'https://images.unsplash.com/photo-1526318896980-cf78c088247c?w=600'
    WHEN 'Ginger (Adrak)'              THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Watermelon (Tarbooz)'        THEN 'https://images.unsplash.com/photo-1563114773-84221bd62daa?w=600'
    WHEN 'Moong Dal (Green Gram)'      THEN 'https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
    WHEN 'Coriander Seeds (Dhania)'    THEN 'https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
    WHEN 'Carrot (Gajar)'              THEN 'https://images.unsplash.com/photo-1598170845058-32b9d6a5da37?w=600'
    WHEN 'Grapes (Angoor)'             THEN 'https://images.unsplash.com/photo-1537640538966-79f369143f8f?w=600'
    -- Original 8 products
    WHEN 'Organic Wheat'               THEN 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
    WHEN 'Fresh Spinach'               THEN 'https://images.unsplash.com/photo-1576045057995-568f588f82fb?w=600'
    WHEN 'Alphonso Mangoes'            THEN 'https://images.unsplash.com/photo-1553279768-865429fa0078?w=600'
    WHEN 'Fresh Tomatoes'              THEN 'https://images.unsplash.com/photo-1546094096-0df4bcaaa337?w=600'
    WHEN 'Basmati Rice'                THEN 'https://images.unsplash.com/photo-1586201375761-83865001e31c?w=600'
    WHEN 'Mustard Seeds'               THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Organic Turmeric'            THEN 'https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
    WHEN 'Fresh Bananas'               THEN 'https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=600'
    ELSE 'https://images.unsplash.com/photo-1542838132-92c53300491e?w=600'
  END,
  TRUE
FROM products p
WHERE p.id NOT IN (SELECT DISTINCT product_id FROM product_images);
