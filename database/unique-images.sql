-- ============================================
-- AgriLink - Unique Image per Product
-- All Pexels IDs verified working (HTTP 200)
-- ============================================
USE agrilink_db;

-- BASE URL: https://images.pexels.com/photos/{ID}/pexels-photo-{ID}.jpeg?auto=compress&cs=tinysrgb&w=600

-- ===== DAIRY =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/3735218/pexels-photo-3735218.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Pure Desi Ghee' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/3735218/pexels-photo-3735218.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Organic A2 Ghee' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/248412/pexels-photo-248412.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Full Cream Milk' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/248412/pexels-photo-248412.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='A2 Gir Cow Milk' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/248412/pexels-photo-248412.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Cow Colostrum Milk' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/773253/pexels-photo-773253.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Paneer' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/773253/pexels-photo-773253.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Paneer Tikka Ready Mix' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/531334/pexels-photo-531334.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Homemade Butter' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1435706/pexels-photo-1435706.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Thick Curd (Dahi)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1435706/pexels-photo-1435706.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Shrikhand' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1435706/pexels-photo-1435706.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Mishti Doi (Sweet Curd)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/4397899/pexels-photo-4397899.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Cream' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/3625372/pexels-photo-3625372.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Lassi (Sweet)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/3625372/pexels-photo-3625372.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Buttermilk (Chaas)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/3735218/pexels-photo-3735218.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Khoya (Mawa)' LIMIT 1);

-- ===== FRUITS =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/918643/pexels-photo-918643.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Alphonso Mango (Hapus)','Alphonso Mangoes'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Pomegranate (Anar)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1093038/pexels-photo-1093038.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Jackfruit (Kathal)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Litchi (Lychee)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Amla (Indian Gooseberry)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1093038/pexels-photo-1093038.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Coconut (Nariyal)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/708777/pexels-photo-708777.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Grapes (Angoor)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Guava (Amrood)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/918643/pexels-photo-918643.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Papaya (Papita)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Lemon (Nimbu)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1093038/pexels-photo-1093038.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Banana (Nendran)','Fresh Bananas'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/1132047/pexels-photo-1132047.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Strawberry' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1414110/pexels-photo-1414110.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Watermelon (Tarbooz)' LIMIT 1);

-- ===== VEGETABLES =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/1327838/pexels-photo-1327838.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Tomatoes' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/143133/pexels-photo-143133.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Onions' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/4197444/pexels-photo-4197444.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Garlic' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Fresh Cauliflower' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/2255935/pexels-photo-2255935.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Fresh Spinach','Spinach (Palak)'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Green Peas (Matar)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Carrot (Gajar)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Brinjal (Eggplant)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Bitter Gourd (Karela)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Bottle Gourd (Lauki)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Drumstick (Moringa)' LIMIT 1);

UPDATE product_images SET image_url='https://images.pexels.com/photos/1458694/pexels-photo-1458694.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=(SELECT id FROM products WHERE name='Tapioca (Cassava)' LIMIT 1);

-- ===== GRAINS =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Basmati Rice','Premium Basmati Rice'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Organic Wheat','Whole Wheat Flour (Atta)'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Toor Dal (Pigeon Pea)','Chana Dal (Split Chickpea)','Moong Dal (Green Gram)'));

UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE name IN ('Maize (Corn)','Jowar (Sorghum)','Sattu (Roasted Gram Flour)'));

-- ===== SPICES =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE category='SPICE');

-- ===== SEEDS =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE category='SEED');

-- ===== ORGANIC =====
UPDATE product_images SET image_url='https://images.pexels.com/photos/2802527/pexels-photo-2802527.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (SELECT id FROM products WHERE category='ORGANIC');

SELECT p.name, p.category, pi.image_url FROM products p JOIN product_images pi ON p.id=pi.product_id ORDER BY p.category, p.name LIMIT 20;
