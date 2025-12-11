-- =============================================================================
-- SCRIPT DE LIMPIEZA TOTAL Y RECREACIÓN (COINCIDE CON MODELOS JAVA)
-- =============================================================================

-- 1. APAGAR SEGURIDAD DE CLAVES FORÁNEAS (OBLIGATORIO PARA LIMPIAR)
SET FOREIGN_KEY_CHECKS = 0;

-- 2. BORRAR TODAS LAS POSIBLES TABLAS
DROP TABLE IF EXISTS orden_items;
DROP TABLE IF EXISTS orden;
DROP TABLE IF EXISTS carrito_items;
DROP TABLE IF EXISTS item_carrito;
DROP TABLE IF EXISTS carrito;
DROP TABLE IF EXISTS pastelitos;
DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS usuarios;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS categorias;

-- 3. CREAMOS LA ESTRUCTURA LIMPIA (COINCIDE EXACTAMENTE CON LOS MODELOS JAVA)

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
CREATE TABLE carrito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT,
    CONSTRAINT fk_carrito_usuario FOREIGN KEY (usuario_id) 
        REFERENCES usuarios(id) ON DELETE CASCADE,
    INDEX idx_usuario (usuario_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Item_Carrito (coincide con ItemCarrito.java - pastelito_id es VARCHAR)
CREATE TABLE item_carrito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    carrito_id BIGINT,
    pastelito_id VARCHAR(50),
    cantidad INT,
    CONSTRAINT fk_item_carrito_carrito FOREIGN KEY (carrito_id) 
        REFERENCES carrito(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_carrito_pastelito FOREIGN KEY (pastelito_id) 
        REFERENCES pastelitos(id) ON DELETE CASCADE,
    INDEX idx_carrito (carrito_id),
    INDEX idx_pastelito (pastelito_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. CARGA DE DATOS

INSERT INTO usuarios (nombre, apellido, email, contrasena) VALUES 
('Test', 'Usuario', 'test@pasteleria.com', '123456'),
('Admin', 'Pasteleria', 'admin@pasteleria.com', 'admin123');

INSERT INTO pastelitos (id, categoria, nombre, precio, descripcion, precio_oferta, image_url) VALUES
('TC001', 'Tortas', 'Torta de Chocolate', 45000.0, 'Deliciosa torta de chocolate con capas de ganache', 40000.0, 'pastel1.png'),
('TC002', 'Tortas', 'Torta de Frutas', 50000.0, 'Mezcla de frutas frescas y crema chantilly', 45000.0, 'pastel2.png'),
('TT001', 'Tortas', 'Torta de Vainilla', 40000.0, 'Bizcocho de vainilla clásico con crema', 35000.0, 'pastel3.png'),
('TT002', 'Tortas', 'Torta de Manjar', 42000.0, 'Torta tradicional con manjar y nueces', 38000.0, 'pastel4.png'),
('PI001', 'Postres', 'Mousse de Chocolate', 5000.0, 'Postre individual cremoso y suave', 4500.0, 'pastel5.png'),
('PI002', 'Postres', 'Tiramisú Clásico', 5500.0, 'Postre italiano con capas de café', 5000.0, 'pastel6.png'),
('PSA001', 'Sin Azúcar', 'Torta de Naranja', 48000.0, 'Torta endulzada naturalmente', NULL, 'pastel7.png'),
('PSA002', 'Sin Azúcar', 'Cheesecake', 47000.0, 'Cheesecake sin azúcar añadida', 42000.0, 'cheesecake.png'),
('PT001', 'Tradicional', 'Empanada de Manzana', 3000.0, 'Empanada rellena de manzanas', NULL, 'pastel8.png'),
('PT002', 'Tradicional', 'Tarta de Santiago', 6000.0, 'Tarta española con almendras', NULL, 'pastel9.png'),
('PG001', 'Sin Gluten', 'Brownie', 4000.0, 'Brownie sin gluten', NULL, 'pastel10.png'),
('PG002', 'Sin Gluten', 'Pan', 3500.0, 'Pan suave y esponjoso', NULL, 'pastel11.png'),
('PV001', 'Vegano', 'Torta de Chocolate Vegana', 50000.0, 'Torta vegana húmeda', 45000.0, 'pastel12.png'),
('PV002', 'Vegano', 'Galletas de Avena', 3500.0, 'Galletas veganas crujientes', NULL, 'pastel13.png'),
('TE001', 'Especial', 'Torta de Boda', 60000.0, 'Torta elegante para bodas', NULL, 'pastel15.png');

-- 5. ENCENDER SEGURIDAD NUEVAMENTE
SET FOREIGN_KEY_CHECKS = 1;
