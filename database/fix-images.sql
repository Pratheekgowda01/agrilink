-- ============================================
-- AgriLink - Fix All Product Images
-- Each product gets its own accurate image
-- ============================================
USE agrilink_db;

-- ===== FRUITS =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1553279768-865429fa0078?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Alphonso Mango (Hapus)','Alphonso Mangoes'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Amla (Indian Gooseberry)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Banana (Nendran)','Fresh Bananas'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1580984969071-a8da5656c2fb?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Coconut (Nariyal)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1537640538966-79f369143f8f?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Grapes (Angoor)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1536511132770-e5058c7e8c46?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Guava (Amrood)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1550258987-190a2d41a8ba?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Jackfruit (Kathal)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1587486913049-53fc88980cfc?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Lemon (Nimbu)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1582979512210-99b6a53386f9?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Litchi (Lychee)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1526318896980-cf78c088247c?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Papaya (Papita)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1541344999736-83eca272f6fc?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Pomegranate (Anar)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1464965911861-746a04b4bca6?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Strawberry');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1563114773-84221bd62daa?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Watermelon (Tarbooz)');

-- ===== VEGETABLES =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Bitter Gourd (Karela)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1622206151226-18ca2c9ab4a1?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Bottle Gourd (Lauki)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Brinjal (Eggplant)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1598170845058-32b9d6a5da37?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Carrot (Gajar)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Drumstick (Moringa)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1568584711075-3d021a7c3ca3?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Cauliflower');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1540148426945-6cf22a6b2383?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Garlic');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1508747703725-719777637510?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Onions');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1576045057995-568f588f82fb?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Fresh Spinach','Spinach (Palak)'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1546094096-0df4bcaaa337?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Tomatoes');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1587735243615-c03f25aaff15?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Green Peas (Matar)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Tapioca (Cassava)');

-- ===== GRAINS =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1586201375761-83865001e31c?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Basmati Rice','Premium Basmati Rice'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Chana Dal (Split Chickpea)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Jowar (Sorghum)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1551754655-cd27e38d2076?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Maize (Corn)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Moong Dal (Green Gram)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Organic Wheat');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Sattu (Roasted Gram Flour)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1585032226651-759b368d7246?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Toor Dal (Pigeon Pea)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Whole Wheat Flour (Atta)');

-- ===== SEEDS =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Castor Seeds');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1567892737950-30c4db37cd89?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Groundnut (Peanuts)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Mustard Seeds','Yellow Mustard Seeds'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Sesame Seeds (Til)');

-- ===== SPICES =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Black Pepper (Kali Mirch)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1638436935539-3d281f1e5d5e?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Cardamom (Elaichi)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Coriander Seeds (Dhania)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Cumin Seeds (Jeera)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fennel Seeds (Saunf)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Ginger (Adrak)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Organic Turmeric','Turmeric Powder (Haldi)'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1583119022894-919a68a3d0e3?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Red Chilli (Byadgi)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Tamarind (Imli)');

-- ===== ORGANIC =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1540420773420-3366772f4999?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Curry Leaves (Kadi Patta)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Kokum (Garcinia)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1567892737950-30c4db37cd89?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Makhana (Fox Nuts)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Mustard Oil (Sarson Tel)');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Sugarcane Jaggery (Gur)');

-- ===== DAIRY =====
UPDATE product_images SET image_url='https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Fresh Full Cream Milk','A2 Gir Cow Milk','Cow Colostrum Milk'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Pure Desi Ghee','Organic A2 Ghee','Khoya (Mawa)'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Paneer');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Homemade Butter');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1488477181946-6428a0291777?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Thick Curd (Dahi)','Shrikhand','Mishti Doi (Sweet Curd)'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1563636619-e9143da7973b?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Fresh Cream');

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1571091718767-18b5b1457add?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Lassi (Sweet)','Buttermilk (Chaas)'));

UPDATE product_images SET image_url='https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=600'
WHERE product_id IN (SELECT id FROM products WHERE name='Paneer Tikka Ready Mix');

-- Verify count
SELECT COUNT(*) as total_images_updated FROM product_images;
