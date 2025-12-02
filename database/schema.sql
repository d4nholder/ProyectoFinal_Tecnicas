CREATE DATABASE IF NOT EXISTS mascotas_db;
USE mascotas_db;

CREATE TABLE IF NOT EXISTS mascotas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL COMMENT 'Perro o Gato',
    raza VARCHAR(100) NOT NULL,
    genero VARCHAR(20) NOT NULL COMMENT 'Masculino o Femenino',
    edad INT NOT NULL,
    vacunado BOOLEAN NOT NULL DEFAULT FALSE,
    estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE' COMMENT 'DISPONIBLE o VENDIDA',
    precio DECIMAL(10, 2) NOT NULL,
    fecha_registro DATE NOT NULL,
    imagen VARCHAR(255) DEFAULT NULL,
    INDEX idx_raza (raza),
    INDEX idx_estado (estado),
    INDEX idx_fecha_registro (fecha_registro)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS facturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_mascota INT NOT NULL,
    nombre_cliente VARCHAR(100) NOT NULL,
    documento_cliente VARCHAR(50) NOT NULL,
    telefono_cliente VARCHAR(20) NOT NULL,
    email_cliente VARCHAR(100) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    iva DECIMAL(10, 2) NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
    fecha_venta TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_mascota) REFERENCES mascotas(id) ON DELETE CASCADE,
    INDEX idx_id_mascota (id_mascota),
    INDEX idx_fecha_venta (fecha_venta)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

