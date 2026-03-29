-- Удаляем старые данные
DELETE FROM printers;
DELETE FROM laptops;
DELETE FROM pcs;

-- Добавляем тестовые данные для PC
INSERT INTO pcs (model, maker, type, price, count, speed, ram, hd, cd) VALUES
('Inspiron 3020', 'Dell', 'Настольный', 45000, 10, 3.2, 16, 512, 'DVD-RW'),
('OptiPlex 7010', 'Dell', 'Настольный', 38000, 5, 2.8, 8, 256, 'DVD-ROM'),
('ThinkCentre M70s', 'Lenovo', 'Настольный', 52000, 8, 3.4, 32, 1024, 'Blu-ray');

-- Добавляем тестовые данные для Laptop
INSERT INTO laptops (model, maker, type, price, count, speed, ram, hd, screen) VALUES
('Latitude 5440', 'Dell', 'Ноутбук', 65000, 7, 2.6, 16, 512, 14.0),
('ThinkPad X1 Carbon', 'Lenovo', 'Ноутбук', 120000, 3, 3.0, 32, 1024, 14.5),
('MacBook Air', 'Apple', 'Ноутбук', 95000, 5, 2.4, 8, 256, 13.3);

-- Добавляем тестовые данные для Printer
INSERT INTO printers (model, maker, type, price, count, color, printer_type) VALUES
('LaserJet M110we', 'HP', 'Принтер', 12000, 15, 'Черно-белый', 'Лазерный'),
('Pixma G2420', 'Canon', 'Принтер', 18000, 8, 'Цветной', 'Струйный'),
('EcoTank L121', 'Epson', 'Принтер', 15000, 12, 'Цветной', 'Струйный');