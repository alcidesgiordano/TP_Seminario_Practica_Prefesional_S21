-- Base de Datos: Despensa Punto y Aparte
-- Sistema de Gestión de Almacén y Ventas
-- Creado: Junio 2026

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS despensa_punto_aparte;
USE despensa_punto_aparte;

-- Tabla: Usuarios
CREATE TABLE usuarios (
    id_usuario INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    rol ENUM('VENDEDOR', 'GERENTE') NOT NULL,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_usuario (usuario),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Clientes
CREATE TABLE clientes (
    id_cliente INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    direccion VARCHAR(255),
    ciudad VARCHAR(100),
    codigo_postal VARCHAR(10),
    deuda_total DECIMAL(10, 2) DEFAULT 0.00,
    activo BOOLEAN DEFAULT TRUE,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_ciudad (ciudad),
    INDEX idx_activo (activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Categorías
CREATE TABLE categorias (
    id_categoria INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT,
    activa BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Proveedores
CREATE TABLE proveedores (
    id_proveedor INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    contacto VARCHAR(100),
    email VARCHAR(100),
    telefono VARCHAR(20),
    direccion VARCHAR(255),
    ciudad VARCHAR(100),
    codigo_postal VARCHAR(10),
    cuit VARCHAR(20) UNIQUE,
    activo BOOLEAN DEFAULT TRUE,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre),
    INDEX idx_cuit (cuit)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Productos
CREATE TABLE productos (
    id_producto INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    codigo_barras VARCHAR(50) UNIQUE NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    cantidad_stock INT NOT NULL DEFAULT 0,
    cantidad_minima INT NOT NULL DEFAULT 5,
    id_categoria INT NOT NULL,
    id_proveedor INT NOT NULL,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria),
    FOREIGN KEY (id_proveedor) REFERENCES proveedores(id_proveedor),
    INDEX idx_codigo_barras (codigo_barras),
    INDEX idx_categoria (id_categoria),
    INDEX idx_stock (cantidad_stock),
    INDEX idx_activo (activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Ventas
CREATE TABLE ventas (
    id_venta INT PRIMARY KEY AUTO_INCREMENT,
    id_cliente INT NOT NULL,
    id_usuario INT NOT NULL,
    fecha_venta DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    monto_total DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    monto_efectivo DECIMAL(10, 2) DEFAULT 0.00,
    monto_credito DECIMAL(10, 2) DEFAULT 0.00,
    estado ENUM('PENDIENTE', 'COMPLETADA', 'CANCELADA') DEFAULT 'PENDIENTE',
    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
    INDEX idx_cliente (id_cliente),
    INDEX idx_fecha (fecha_venta),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Detalles de Venta
CREATE TABLE detalles_venta (
    id_detalle_venta INT PRIMARY KEY AUTO_INCREMENT,
    id_venta INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta) ON DELETE CASCADE,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto),
    INDEX idx_venta (id_venta),
    INDEX idx_producto (id_producto)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Compras
CREATE TABLE compras (
    id_compra INT PRIMARY KEY AUTO_INCREMENT,
    id_proveedor INT NOT NULL,
    id_usuario INT NOT NULL,
    fecha_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    monto_total DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    numero_factura VARCHAR(50),
    estado ENUM('PENDIENTE', 'COMPLETADA', 'CANCELADA') DEFAULT 'PENDIENTE',
    FOREIGN KEY (id_proveedor) REFERENCES proveedores(id_proveedor),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
    INDEX idx_proveedor (id_proveedor),
    INDEX idx_fecha (fecha_compra),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Detalles de Compra
CREATE TABLE detalles_compra (
    id_detalle_compra INT PRIMARY KEY AUTO_INCREMENT,
    id_compra INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (id_compra) REFERENCES compras(id_compra) ON DELETE CASCADE,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto),
    INDEX idx_compra (id_compra),
    INDEX idx_producto (id_producto)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Deudas
CREATE TABLE deudas (
    id_deuda INT PRIMARY KEY AUTO_INCREMENT,
    id_cliente INT NOT NULL,
    id_venta INT NOT NULL,
    monto_original DECIMAL(10, 2) NOT NULL,
    monto_pendiente DECIMAL(10, 2) NOT NULL,
    fecha_creacion DATE NOT NULL DEFAULT CURDATE(),
    fecha_vencimiento DATE NOT NULL,
    estado ENUM('PENDIENTE', 'PAGADA', 'VENCIDA') DEFAULT 'PENDIENTE',
    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta),
    INDEX idx_cliente (id_cliente),
    INDEX idx_estado (estado),
    INDEX idx_vencimiento (fecha_vencimiento)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Pagos de Deudas
CREATE TABLE pagos_deudas (
    id_pago INT PRIMARY KEY AUTO_INCREMENT,
    id_deuda INT NOT NULL,
    monto_pagado DECIMAL(10, 2) NOT NULL,
    fecha_pago DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    metodo_pago ENUM('EFECTIVO', 'TRANSFERENCIA', 'CHEQUE') NOT NULL,
    FOREIGN KEY (id_deuda) REFERENCES deudas(id_deuda),
    INDEX idx_deuda (id_deuda),
    INDEX idx_fecha (fecha_pago)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: Stock (Auditoría)
CREATE TABLE movimientos_stock (
    id_movimiento INT PRIMARY KEY AUTO_INCREMENT,
    id_producto INT NOT NULL,
    tipo_movimiento ENUM('ENTRADA', 'SALIDA', 'AJUSTE') NOT NULL,
    cantidad INT NOT NULL,
    cantidad_anterior INT NOT NULL,
    cantidad_nueva INT NOT NULL,
    motivo VARCHAR(255),
    id_usuario INT NOT NULL,
    fecha_movimiento TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
    INDEX idx_producto (id_producto),
    INDEX idx_fecha (fecha_movimiento)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar categorías de ejemplo
INSERT INTO categorias (nombre, descripcion) VALUES
('Lácteos', 'Productos lácteos y derivados'),
('Panadería', 'Pan, facturas y productos de panadería'),
('Aceites', 'Aceites y grasas'),
('Granos', 'Arroz, harina y otros granos'),
('Bebidas', 'Bebidas diversas'),
('Conservas', 'Productos enlatados y conservados'),
('Higiene', 'Productos de higiene personal'),
('Limpieza', 'Productos de limpieza del hogar');

-- Insertar proveedores de ejemplo
INSERT INTO proveedores (nombre, contacto, email, telefono, ciudad, cuit) VALUES
('Lácteos SA', 'Juan Pérez', 'contacto@lacteos.com', '3512345678', 'Córdoba', '20123456789'),
('Panadería Local', 'María García', 'info@panaderia.com', '3512345679', 'Salsipuedes', '20987654321'),
('Importadora', 'Carlos López', 'ventas@importadora.com', '3512345680', 'Córdoba', '20555666777');

-- Insertar usuario de ejemplo
INSERT INTO usuarios (nombre, apellido, email, usuario, contrasena, rol) VALUES
('Admin', 'Sistema', 'admin@despensa.com', 'admin', 'admin123', 'GERENTE'),
('Vendedor', 'Ejemplo', 'vendedor@despensa.com', 'vendedor', 'vend123', 'VENDEDOR');

-- Crear vistas útiles

-- Vista: Productos con bajo stock
CREATE VIEW productos_bajo_stock AS
SELECT 
    p.id_producto,
    p.nombre,
    p.cantidad_stock,
    p.cantidad_minima,
    c.nombre as categoria,
    pr.nombre as proveedor
FROM productos p
JOIN categorias c ON p.id_categoria = c.id_categoria
JOIN proveedores pr ON p.id_proveedor = pr.id_proveedor
WHERE p.cantidad_stock <= p.cantidad_minima AND p.activo = TRUE;

-- Vista: Clientes con deuda
CREATE VIEW clientes_con_deuda AS
SELECT 
    c.id_cliente,
    CONCAT(c.nombre, ' ', c.apellido) as nombre_completo,
    c.email,
    c.telefono,
    c.deuda_total,
    COUNT(d.id_deuda) as cantidad_deudas
FROM clientes c
LEFT JOIN deudas d ON c.id_cliente = d.id_cliente AND d.estado = 'PENDIENTE'
WHERE c.deuda_total > 0 AND c.activo = TRUE
GROUP BY c.id_cliente;

-- Vista: Resumen de ventas diarias
CREATE VIEW resumen_ventas_diarias AS
SELECT 
    DATE(v.fecha_venta) as fecha,
    COUNT(v.id_venta) as cantidad_ventas,
    SUM(v.monto_total) as monto_total,
    SUM(v.monto_efectivo) as monto_efectivo,
    SUM(v.monto_credito) as monto_credito
FROM ventas v
WHERE v.estado = 'COMPLETADA'
GROUP BY DATE(v.fecha_venta);

-- Vista: Valor total del inventario
CREATE VIEW valor_inventario AS
SELECT 
    c.nombre as categoria,
    COUNT(p.id_producto) as cantidad_productos,
    SUM(p.cantidad_stock) as cantidad_total,
    SUM(p.cantidad_stock * p.precio_unitario) as valor_total
FROM productos p
JOIN categorias c ON p.id_categoria = c.id_categoria
WHERE p.activo = TRUE
GROUP BY c.id_categoria;
