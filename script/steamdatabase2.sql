CREATE DATABASE IF NOT EXISTS steamlite_db;
USE steamlite_db;

CREATE TABLE IF NOT EXISTS desarrolladores (
    codigo_estudio VARCHAR(10) PRIMARY KEY,
    nombre_estudio VARCHAR(100) NOT NULL,
    pais VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS productos_digitales (
    codigo VARCHAR(15) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    precio_base DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    codigo_estudio VARCHAR(10) NOT NULL,
    genero VARCHAR(30) NULL,
    peso_gb DECIMAL(6, 2) NULL,
    juego_base VARCHAR(100) NULL,
    tipo_contenido VARCHAR(30) NULL,
    cantidad_juegos INT NULL,
    porcentaje_descuento DECIMAL(5, 2) NULL,
    FOREIGN KEY (codigo_estudio) REFERENCES desarrolladores(codigo_estudio)
);

-- Estudios desarrolladores
INSERT IGNORE INTO desarrolladores (codigo_estudio, nombre_estudio, pais) VALUES
('DEV-01', 'Valve Corporation', 'Estados Unidos'),
('DEV-02', 'CD Projekt Red', 'Polonia'),
('DEV-03', 'Team Cherry', 'Australia'),
('DEV-002', 'Coffee Stain Studios', 'Suecia'),
('DEV-003', 'RobTop Games', 'Suecia'),
('DEV-005', 'Gameplay Group International', 'Estados Unidos');

-- Juegos con precios originales de Steam
INSERT IGNORE INTO productos_digitales (codigo, tipo, nombre, precio_base, estado, codigo_estudio, genero, peso_gb) VALUES
('STM-1001', 'JUEGO', 'Half-Life 2', 5990.00, 'Disponible', 'DEV-01', 'Acción', 6.50),
('STM-1002', 'JUEGO', 'Satisfactory', 19000.00, 'Disponible', 'DEV-002', 'Construcción', 20.00),
('STM-1003', 'JUEGO', 'Geometry Dash', 3000.00, 'Disponible', 'DEV-003', 'Plataformas', 0.10),
('STM-1004', 'JUEGO', 'Half-Life', 5750.00, 'Disponible', 'DEV-01', 'Acción FPS', 0.40),
('STM-1005', 'JUEGO', 'Avatar Legends: The Fighting Game', 15500.00, 'Disponible', 'DEV-005', 'Lucha', 3.60);

-- DLC de ejemplo
INSERT IGNORE INTO productos_digitales (codigo, tipo, nombre, precio_base, estado, codigo_estudio, juego_base, tipo_contenido) VALUES
('STM-2001', 'DLC', 'Phantom Liberty', 19990.00, 'Disponible', 'DEV-02', 'Cyberpunk 2077', 'Expansión');