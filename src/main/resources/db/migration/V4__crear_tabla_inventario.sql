-- Este archivo lo ejecuta Flyway automáticamente al iniciar el proyecto
-- Sirve para crear la tabla inventario en la base de datos

CREATE TABLE inventario (

    -- Identificador único del registro de inventario
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Id del producto asociado al inventario
    producto_id BIGINT NOT NULL UNIQUE,

    -- Nombre del producto
    nombre_producto VARCHAR(100) NOT NULL,

    -- Cantidad actual disponible del producto
    stock_actual INT NOT NULL,

    -- Cantidad mínima recomendada antes de considerar bajo stock
    stock_minimo INT NOT NULL,

    -- Ubicación física del producto
    ubicacion VARCHAR(100) NOT NULL,

    -- Estado del inventario, por ejemplo DISPONIBLE, BAJO_STOCK o SIN_STOCK
    estado VARCHAR(40) NOT NULL
);