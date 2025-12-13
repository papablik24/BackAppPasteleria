-- =============================================================================
-- SCRIPT DE LIMPIEZA TOTAL Y RECREACIÓN (COINCIDE CON MODELOS JAVA)
-- =============================================================================

-- 0. SELECCIONAR O CREAR LA BASE DE DATOS (Recomendado ponerlo al inicio)
CREATE DATABASE IF NOT EXISTS app_pasteleria_db;
USE app_pasteleria_db;

-- 1. APAGAR SEGURIDAD DE CLAVES FORÁNEAS (OBLIGATORIO PARA LIMPIAR)
SET FOREIGN_KEY_CHECKS = 0;

-- 2. BORRAR TODAS LAS POSIBLES TABLAS
DROP TABLE IF EXISTS orden_items;
DROP TABLE IF EXISTS orden;
DROP TABLE IF EXISTS carrito_items; -- Por si acaso existía con otro nombre
DROP TABLE IF EXISTS item_carrito;
DROP TABLE IF EXISTS carrito;
DROP TABLE IF EXISTS pastelitos;
DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS usuarios;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS categorias;
DROP TABLE IF EXISTS meal; -- Borramos la tabla extra si existe

-- 3. CREAMOS LA ESTRUCTURA LIMPIA

-- Tabla Usuarios (coincide con Usuario.java)
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    apellido VARCHAR(255),
    email VARCHAR(255),
    contrasena VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Pastelitos (coincide con Pastelito.java - ID es VARCHAR)
CREATE TABLE pastelitos (
    id VARCHAR(50) PRIMARY KEY,
    categoria VARCHAR(255),
    nombre VARCHAR(255),
    descripcion VARCHAR(1000),
    precio DOUBLE,
    precio_oferta DOUBLE,
    image_url VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Carrito (coincide con Carrito.java)
-- AHORA INCLUYE nombre_usuario
CREATE TABLE carrito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT,
    nombre_usuario VARCHAR(255), -- Columna nueva solicitada
    CONSTRAINT fk_carrito_usuario FOREIGN KEY (usuario_id) 
        REFERENCES usuarios(id) ON DELETE CASCADE,
    INDEX idx_usuario (usuario_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Item_Carrito (coincide con ItemCarrito.java - pastelito_id es VARCHAR)
-- AHORA INCLUYE nombre_pastelito
CREATE TABLE item_carrito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    carrito_id BIGINT,
    pastelito_id VARCHAR(50),
    nombre_pastelito VARCHAR(255), -- Columna nueva solicitada
    cantidad INT,
    CONSTRAINT fk_item_carrito_carrito FOREIGN KEY (carrito_id) 
        REFERENCES carrito(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_carrito_pastelito FOREIGN KEY (pastelito_id) 
        REFERENCES pastelitos(id) ON DELETE CASCADE,
    INDEX idx_carrito (carrito_id),
    INDEX idx_pastelito (pastelito_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla extra (Meal) que tenías en el script original
CREATE TABLE IF NOT EXISTS `meal` (
  `id_meal` VARCHAR(255) NOT NULL,
  `str_meal` VARCHAR(255),
  `str_meal_thumb` VARCHAR(255),
  PRIMARY KEY (`id_meal`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. CARGA DE DATOS

INSERT INTO usuarios (nombre, apellido, email, contrasena) VALUES 
('Test', 'Usuario', 'test@pasteleria.com', '123456'),
('Admin', 'Pasteleria', 'admin@pasteleria.com', 'admin123');

INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image_url) VALUES
('TC001', 'Tortas Cuadradas', 'Torta Cuadrada de Chocolate', 45000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', NULL, 'pastel1.png'),
('TC002', 'Tortas Cuadradas', 'Torta Cuadrada de Frutas', 50000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', 25000.0, 'pastel2.png'),
('TT001', 'Tortas Circulares', 'Torta Circular de Vainilla', 40000.0, 'Bizcocho de vainilla clásico relleno con crema pastelera y cubierto con un glaseado dulce, perfecto para cualquier ocasión.', 32000.0, 'pastel3.png'),
('TT002', 'Tortas Circulares', 'Torta Circular de Manjar', 42000.0, 'Torta tradicional chilena con manjar y nueces, un deleite para los amantes de los sabores dulces y clásicos.', 32000.0, 'pastel4.png'),
('PI001', 'Postres Individuales', 'Mousse de Chocolate', 5000.0, 'Postre individual cremoso y suave, hecho con chocolate de alta calidad, ideal para los amantes del chocolate.', 3200.0, 'pastel5.png'),
('PI002', 'Postres Individuales', 'Tiramisú Clásico', 5500.0, 'Un postre italiano individual con capas de café, mascarpone y cacao, perfecto para finalizar cualquier comida.', 4000.0, 'pastel6.png'),
('PSA001', 'Productos Sin Azúcar', 'Torta Sin Azúcar de Naranja', 48000.0, 'Torta ligera y deliciosa, endulzada naturalmente, ideal para quienes buscan opciones más saludables.', NULL, 'pastel7.png'),
('PSA002', 'Productos Sin Azúcar', 'Cheesecake Sin Azúcar', 47000.0, 'Suave y cremoso, este cheesecake es una opción perfecta para disfrutar sin culpa.', 35000.0, 'cheesecake.png'),
('PT001', 'Pastelería Tradicional', 'Empanada de Manzana', 3000.0, 'Pastelería tradicional rellena de manzanas especiadas, perfecta para un dulce desayuno o merienda.', NULL, 'pastel8.png'),
('PT002', 'Pastelería Tradicional', 'Tarta de Santiago', 6000.0, 'Tradicional tarta española hecha con almendras, azúcar, y huevos, una delicia para los amantes de los postres clásicos.', NULL, 'pastel9.png'),
('PG001', 'Productos Sin Gluten', 'Brownie Sin Gluten', 4000.0, 'Rico y denso, este brownie es perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.', NULL, 'pastel10.png'),
('PG002', 'Productos Sin Gluten', 'Pan Sin Gluten', 3500.0, 'Suave y esponjoso, ideal para sándwiches o para acompañar cualquier comida.', NULL, 'pastel11.png'),
('PV001', 'Productos Veganos', 'Torta Vegana de Chocolate', 50000.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', 36500.0, 'pastel14.png'),
('PV002', 'Productos Veganos', 'Galletas Veganas de Avena', 3500.0, 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales', NULL, 'pastel13.png'),
('TE002', 'Tortas Especiales', 'Torta Especial de Boda', 60000.0, 'Elegante y deliciosa, esta torta está diseñada para ser el centro de atención en cualquier boda.', NULL, 'pastel15.png');

-- 5. ENCENDER SEGURIDAD NUEVAMENTE
SET FOREIGN_KEY_CHECKS = 1;