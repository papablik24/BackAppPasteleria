-- Si la tabla ya existe, intentamos limpiar datos viejos para no duplicar errores (Opcional)
DELETE FROM pastelitos;

-- 1. Torta Cuadrada de Chocolate
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('TC001', 'Tortas Cuadradas', 'Torta Cuadrada de Chocolate', 45000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', NULL, 'pastel1');

-- 2. Torta Cuadrada de Frutas
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('TC002', 'Tortas Cuadradas', 'Torta Cuadrada de Frutas', 50000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', 25000.0, 'pastel2');

-- 3. Torta Circular de Vainilla
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('TT001', 'Tortas Circulares', 'Torta Circular de Vainilla', 40000.0, 'Bizcocho de vainilla clásico relleno con crema pastelera y cubierto con un glaseado dulce, perfecto para cualquier ocasión.', 32000.0, 'pastel3');

-- 4. Torta Circular de Manjar
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('TT002', 'Tortas Circulares', 'Torta Circular de Manjar', 42000.0, 'Torta tradicional chilena con manjar y nueces, un deleite para los amantes de los sabores dulces y clásicos.', 32000.0, 'pastel4');

-- 5. Mousse de Chocolate
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PI001', 'Postres Individuales', 'Mousse de Chocolate', 5000.0, 'Postre individual cremoso y suave, hecho con chocolate de alta calidad, ideal para los amantes del chocolate.', 3200.0, 'pastel5');

-- 6. Tiramisú Clásico
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PI002', 'Postres Individuales', 'Tiramisú Clásico', 5500.0, 'Un postre italiano individual con capas de café, mascarpone y cacao, perfecto para finalizar cualquier comida.', 4000.0, 'pastel6');

-- 7. Torta Sin Azúcar de Naranja
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PSA001', 'Productos Sin Azúcar', 'Torta Sin Azúcar de Naranja', 48000.0, 'Torta ligera y deliciosa, endulzada naturalmente, ideal para quienes buscan opciones más saludables.', NULL, 'pastel7');

-- 8. Cheesecake Sin Azúcar
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PSA002', 'Productos Sin Azúcar', 'Cheesecake Sin Azúcar', 47000.0, 'Suave y cremoso, este cheesecake es una opción perfecta para disfrutar sin culpa.', 35000.0, 'cheesecake');

-- 9. Empanada de Manzana
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PT001', 'Pastelería Tradicional', 'Empanada de Manzana', 3000.0, 'Pastelería tradicional rellena de manzanas especiadas, perfecta para un dulce desayuno o merienda.', NULL, 'pastel8');

-- 10. Tarta de Santiago
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PT002', 'Pastelería Tradicional', 'Tarta de Santiago', 6000.0, 'Tradicional tarta española hecha con almendras, azúcar, y huevos, una delicia para los amantes de los postres clásicos.', NULL, 'pastel9');

-- 11. Brownie Sin Gluten
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PG001', 'Productos Sin Gluten', 'Brownie Sin Gluten', 4000.0, 'Rico y denso, este brownie es perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.', NULL, 'pastel10');

-- 12. Pan Sin Gluten
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PG002', 'Productos Sin Gluten', 'Pan Sin Gluten', 3500.0, 'Suave y esponjoso, ideal para sándwiches o para acompañar cualquier comida.', NULL, 'pastel11');

-- 13. Torta Vegana de Chocolate
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PV001', 'Productos Veganos', 'Torta Vegana de Chocolate', 50000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', 36500.0, 'pastel14');

-- 14. Galletas Veganas de Avena
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('PV002', 'Productos Veganos', 'Galletas Veganas de Avena', 3500.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', NULL, 'pastel13');

-- 15. Torta Especial de Boda
INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image) 
VALUES ('TE002', 'Tortas Especiales', 'Torta Especial de Boda', 60000.0, 'Elegante y deliciosa, esta torta está diseñada para ser el centro de atención en cualquier boda.', NULL, 'pastel15');