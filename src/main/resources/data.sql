-- Seed users
INSERT INTO users (id, name, email, password, role)
VALUES (1, 'Admin User', 'admin@hospital.com', 'admin123', 'ADMIN')
ON DUPLICATE KEY UPDATE name = VALUES(name), password = VALUES(password), role = VALUES(role);

INSERT INTO users (id, name, email, password, role)
VALUES (2, 'Staff User', 'staff@hospital.com', 'staff123', 'STAFF')
ON DUPLICATE KEY UPDATE name = VALUES(name), password = VALUES(password), role = VALUES(role);

INSERT INTO users (id, name, email, password, role)
VALUES (3, 'Normal User', 'user@hospital.com', 'user123', 'USER')
ON DUPLICATE KEY UPDATE name = VALUES(name), password = VALUES(password), role = VALUES(role);

-- Seed patients
INSERT INTO patients (id, name, ward, type)
VALUES (1, 'Ravi Kumar', 'Ward-A', 'GENERAL')
ON DUPLICATE KEY UPDATE name = VALUES(name), ward = VALUES(ward), type = VALUES(type);

INSERT INTO patients (id, name, ward, type)
VALUES (2, 'Anita Sharma', 'ICU-1', 'ICU')
ON DUPLICATE KEY UPDATE name = VALUES(name), ward = VALUES(ward), type = VALUES(type);

-- Seed food menu
INSERT INTO food_menu (id, name, category, price)
VALUES (1, 'Idli', 'Breakfast', 40.00)
ON DUPLICATE KEY UPDATE category = VALUES(category), price = VALUES(price);

INSERT INTO food_menu (id, name, category, price)
VALUES (2, 'Veg Thali', 'Lunch', 120.00)
ON DUPLICATE KEY UPDATE category = VALUES(category), price = VALUES(price);

INSERT INTO food_menu (id, name, category, price)
VALUES (3, 'Soup', 'Dinner', 70.00)
ON DUPLICATE KEY UPDATE category = VALUES(category), price = VALUES(price);

-- Seed ICU diets (for ICU patient id = 2)
INSERT INTO icu_diets (id, patient_id, meal_time, food_item)
VALUES (1, 2, 'BREAKFAST', 'Oats Porridge')
ON DUPLICATE KEY UPDATE meal_time = VALUES(meal_time), food_item = VALUES(food_item);

INSERT INTO icu_diets (id, patient_id, meal_time, food_item)
VALUES (2, 2, 'LUNCH', 'Boiled Vegetables')
ON DUPLICATE KEY UPDATE meal_time = VALUES(meal_time), food_item = VALUES(food_item);

INSERT INTO icu_diets (id, patient_id, meal_time, food_item)
VALUES (3, 2, 'DINNER', 'Clear Soup')
ON DUPLICATE KEY UPDATE meal_time = VALUES(meal_time), food_item = VALUES(food_item);

-- Seed orders and order items
INSERT INTO orders (id, user_id, patient_id, total_price, status)
VALUES (1, 3, 1, 160.00, 'PREPARING')
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id), patient_id = VALUES(patient_id), total_price = VALUES(total_price), status = VALUES(status);

INSERT INTO orders (id, user_id, patient_id, total_price, status)
VALUES (2, 2, NULL, 70.00, 'READY')
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id), patient_id = VALUES(patient_id), total_price = VALUES(total_price), status = VALUES(status);

INSERT INTO order_items (id, order_id, food_id, quantity)
VALUES (1, 1, 1, 1)
ON DUPLICATE KEY UPDATE order_id = VALUES(order_id), food_id = VALUES(food_id), quantity = VALUES(quantity);

INSERT INTO order_items (id, order_id, food_id, quantity)
VALUES (2, 1, 2, 1)
ON DUPLICATE KEY UPDATE order_id = VALUES(order_id), food_id = VALUES(food_id), quantity = VALUES(quantity);

INSERT INTO order_items (id, order_id, food_id, quantity)
VALUES (3, 2, 3, 1)
ON DUPLICATE KEY UPDATE order_id = VALUES(order_id), food_id = VALUES(food_id), quantity = VALUES(quantity);
