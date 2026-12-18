-- L-7: Sample HS codes data for testing HS code autocomplete functionality
-- This is a subset of common HS codes for demonstration purposes.
-- In production, the full HS code database would be loaded via the data pipeline.

USE TradeData;

-- Create hs_codes table if it doesn't exist
CREATE TABLE IF NOT EXISTS hs_codes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    description TEXT NOT NULL,
    chapter VARCHAR(2),
    section VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    INDEX idx_code (code),
    INDEX idx_chapter (chapter),
    INDEX idx_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert sample HS codes
INSERT IGNORE INTO hs_codes (code, description, chapter, section, is_active) VALUES
-- Chapter 09: Coffee, tea, spices
('0910.30', 'Turmeric (curcuma)', '09', 'Vegetable Products', TRUE),
('0910.11', 'Ginger (not crushed nor ground)', '09', 'Vegetable Products', TRUE),
('0910.12', 'Ginger (crushed or ground)', '09', 'Vegetable Products', TRUE),
('0910.20', 'Saffron', '09', 'Vegetable Products', TRUE),
('0910.91', 'Mixtures of spices', '09', 'Vegetable Products', TRUE),
('0910.99', 'Other spices', '09', 'Vegetable Products', TRUE),
('0901.11', 'Coffee (not roasted, not decaffeinated)', '09', 'Vegetable Products', TRUE),
('0902.10', 'Green tea (not fermented)', '09', 'Vegetable Products', TRUE),
('0902.20', 'Black tea (fermented)', '09', 'Vegetable Products', TRUE),

-- Chapter 52: Cotton
('5201.00', 'Cotton, not carded or combed', '52', 'Textiles', TRUE),
('5209.11', 'Cotton fabric, unbleached', '52', 'Textiles', TRUE),
('5209.31', 'Cotton fabric, dyed', '52', 'Textiles', TRUE),

-- Chapter 61: Knitted or crocheted apparel
('6109.10', 'T-shirts, singlets and other vests, of cotton', '61', 'Textiles', TRUE),
('6109.90', 'T-shirts, singlets and other vests, of other textile materials', '61', 'Textiles', TRUE),
('6110.20', 'Pullovers, cardigans and similar articles, of cotton', '61', 'Textiles', TRUE),
('6110.30', 'Pullovers, cardigans and similar articles, of man-made fibres', '61', 'Textiles', TRUE),

-- Chapter 62: Woven apparel
('6203.42', 'Men''s or boys'' trousers of cotton', '62', 'Textiles', TRUE),
('6204.62', 'Women''s or girls'' trousers of cotton', '62', 'Textiles', TRUE),
('6205.20', 'Men''s or boys'' shirts of cotton', '62', 'Textiles', TRUE),
('6206.40', 'Women''s or girls'' blouses of man-made fibres', '62', 'Textiles', TRUE),

-- Chapter 71: Precious stones and metals
('7113.11', 'Articles of jewellery of silver', '71', 'Precious Materials', TRUE),
('7113.19', 'Articles of jewellery of other precious metal', '71', 'Precious Materials', TRUE),
('7116.20', 'Articles of precious or semi-precious stones', '71', 'Precious Materials', TRUE),

-- Chapter 84: Machinery and mechanical appliances
('8471.30', 'Portable automatic data processing machines, weighing not more than 10 kg', '84', 'Machinery', TRUE),
('8471.41', 'Data processing machines with keyboard and display', '84', 'Machinery', TRUE),
('8471.49', 'Other data processing machines', '84', 'Machinery', TRUE),
('8471.50', 'Processing units for data processing machines', '84', 'Machinery', TRUE),
('8471.60', 'Input or output units for data processing machines', '84', 'Machinery', TRUE),
('8471.70', 'Storage units for data processing machines', '84', 'Machinery', TRUE),

-- Chapter 85: Electrical machinery and equipment
('8517.12', 'Telephones for cellular networks or for other wireless networks', '85', 'Electronics', TRUE),
('8517.62', 'Machines for reception, conversion of voice, images or other data', '85', 'Electronics', TRUE),
('8528.72', 'Reception apparatus for television', '85', 'Electronics', TRUE),

-- Chapter 87: Vehicles
('8703.21', 'Motor cars with spark-ignition engine of 1000 cc or less', '87', 'Vehicles', TRUE),
('8703.23', 'Motor cars with spark-ignition engine of 1500-3000 cc', '87', 'Vehicles', TRUE),
('8703.24', 'Motor cars with spark-ignition engine exceeding 3000 cc', '87', 'Vehicles', TRUE),
('8703.32', 'Motor cars with diesel engine of 1500-2500 cc', '87', 'Vehicles', TRUE),

-- Chapter 94: Furniture
('9403.30', 'Wooden furniture of a kind used in offices', '94', 'Furniture', TRUE),
('9403.60', 'Other wooden furniture', '94', 'Furniture', TRUE),
('9404.21', 'Mattresses of cellular rubber or plastics', '94', 'Furniture', TRUE),
('9404.90', 'Other articles of bedding', '94', 'Furniture', TRUE),

-- Additional common export items
('1006.30', 'Semi-milled or wholly milled rice', '10', 'Vegetable Products', TRUE),
('1006.40', 'Broken rice', '10', 'Vegetable Products', TRUE),
('0713.10', 'Peas, dried, shelled', '07', 'Vegetable Products', TRUE),
('0713.20', 'Chickpeas (garbanzos), dried, shelled', '07', 'Vegetable Products', TRUE),
('0713.31', 'Beans of the species Vigna mungo or Vigna radiata', '07', 'Vegetable Products', TRUE),
('0801.11', 'Coconuts, desiccated', '08', 'Vegetable Products', TRUE),
('0801.19', 'Coconuts, other', '08', 'Vegetable Products', TRUE),
('1511.10', 'Crude palm oil', '15', 'Animal/Vegetable Fats', TRUE),
('1511.90', 'Palm oil, other than crude', '15', 'Animal/Vegetable Fats', TRUE);

-- Display count of inserted records
SELECT COUNT(*) as total_hs_codes FROM hs_codes;
