-- ============================================
-- Delete all products with duplicate/shared images
-- Keep ONLY products with unique images
-- ============================================
USE agrilink_db;

SET FOREIGN_KEY_CHECKS = 0;

-- Products to DELETE (sharing same image as another product)
-- IDs identified from the audit above

-- FRUITS with duplicate images (sharing 1132047 or 1093038 or 918643)
DELETE FROM product_images WHERE product_id IN (3,8,16,33,38,40,44,51,53);
DELETE FROM order_items WHERE product_id IN (3,8,16,33,38,40,44,51,53);
DELETE FROM cart WHERE product_id IN (3,8,16,33,38,40,44,51,53);
DELETE FROM wishlist WHERE product_id IN (3,8,16,33,38,40,44,51,53);
DELETE FROM reviews WHERE product_id IN (3,8,16,33,38,40,44,51,53);
DELETE FROM products WHERE id IN (3,8,16,33,38,40,44,51,53);

-- VEGETABLES with NULL or duplicate images (sharing 1458694)
-- Keep: Fresh Tomatoes(4), Fresh Onions(17), Fresh Garlic(22), Fresh Spinach(2), Spinach Palak(50)
-- Delete: 9(tamato), 13(cauliflower), 14(green peas), 26(brinjal), 27(bitter gourd),
--         28(drumstick), 34(tapioca), 52(bottle gourd), 58(carrot)
DELETE FROM product_images WHERE product_id IN (9,13,14,26,27,28,34,52,58);
DELETE FROM order_items WHERE product_id IN (9,13,14,26,27,28,34,52,58);
DELETE FROM cart WHERE product_id IN (9,13,14,26,27,28,34,52,58);
DELETE FROM wishlist WHERE product_id IN (9,13,14,26,27,28,34,52,58);
DELETE FROM reviews WHERE product_id IN (9,13,14,26,27,28,34,52,58);
DELETE FROM products WHERE id IN (9,13,14,26,27,28,34,52,58);

-- GRAINS: All share 1537169 - keep only Basmati Rice(5) and Organic Wheat(1)
-- Delete: 10,11,18,29,39,41,43,56
DELETE FROM product_images WHERE product_id IN (10,11,18,29,39,41,43,56);
DELETE FROM order_items WHERE product_id IN (10,11,18,29,39,41,43,56);
DELETE FROM cart WHERE product_id IN (10,11,18,29,39,41,43,56);
DELETE FROM wishlist WHERE product_id IN (10,11,18,29,39,41,43,56);
DELETE FROM reviews WHERE product_id IN (10,11,18,29,39,41,43,56);
DELETE FROM products WHERE id IN (10,11,18,29,39,41,43,56);

-- SEEDS: All share 1537169 - delete all 5 seeds
-- IDs: 6,12,20,21,49
DELETE FROM product_images WHERE product_id IN (6,12,20,21,49);
DELETE FROM order_items WHERE product_id IN (6,12,20,21,49);
DELETE FROM cart WHERE product_id IN (6,12,20,21,49);
DELETE FROM wishlist WHERE product_id IN (6,12,20,21,49);
DELETE FROM reviews WHERE product_id IN (6,12,20,21,49);
DELETE FROM products WHERE id IN (6,12,20,21,49);

-- SPICES: All share 2802527 - delete all 10 spices
-- IDs: 7,23,24,25,31,32,46,48,54,57
DELETE FROM product_images WHERE product_id IN (7,23,24,25,31,32,46,48,54,57);
DELETE FROM order_items WHERE product_id IN (7,23,24,25,31,32,46,48,54,57);
DELETE FROM cart WHERE product_id IN (7,23,24,25,31,32,46,48,54,57);
DELETE FROM wishlist WHERE product_id IN (7,23,24,25,31,32,46,48,54,57);
DELETE FROM reviews WHERE product_id IN (7,23,24,25,31,32,46,48,54,57);
DELETE FROM products WHERE id IN (7,23,24,25,31,32,46,48,54,57);

-- ORGANIC: All share 2802527 - delete all 5 organic
-- IDs: 19,35,36,42,47
DELETE FROM product_images WHERE product_id IN (19,35,36,42,47);
DELETE FROM order_items WHERE product_id IN (19,35,36,42,47);
DELETE FROM cart WHERE product_id IN (19,35,36,42,47);
DELETE FROM wishlist WHERE product_id IN (19,35,36,42,47);
DELETE FROM reviews WHERE product_id IN (19,35,36,42,47);
DELETE FROM products WHERE id IN (19,35,36,42,47);

-- Also fix Watermelon - it has 1132047 (wrong, should be unique)
-- Watermelon ID=55 - update to correct image
UPDATE product_images SET image_url='https://images.pexels.com/photos/1414110/pexels-photo-1414110.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=55;

-- Fix Fresh Garlic - currently has 1458694 (same as others) - update to unique
UPDATE product_images SET image_url='https://images.pexels.com/photos/4197444/pexels-photo-4197444.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=22;

-- Fix Fresh Onions - update to unique
UPDATE product_images SET image_url='https://images.pexels.com/photos/143133/pexels-photo-143133.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=17;

-- Fix Fresh Tomatoes - update to unique
UPDATE product_images SET image_url='https://images.pexels.com/photos/1327838/pexels-photo-1327838.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id=4;

-- Fix Fresh Spinach and Spinach Palak - update to unique
UPDATE product_images SET image_url='https://images.pexels.com/photos/2255935/pexels-photo-2255935.jpeg?auto=compress&cs=tinysrgb&w=600'
WHERE product_id IN (2,50);

SET FOREIGN_KEY_CHECKS = 1;

-- Final check - show remaining products with unique images
SELECT p.id, p.name, p.category, pi.image_url
FROM products p
LEFT JOIN product_images pi ON p.id=pi.product_id
ORDER BY p.category, p.name;
