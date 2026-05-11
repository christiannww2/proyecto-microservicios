-- Este archivo lo ejecuta Flyway automáticamente al iniciar el proyecto
-- Sirve para crear la tabla detalle_pedido en la base de datos

CREATE TABLE detalle_pedido (

    -- Identificador único del detalle del pedido
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Id del pedido al que pertenece este detalle
    pedido_id BIGINT NOT NULL,

    -- Id del producto comprado
    producto_id BIGINT NOT NULL,

    -- Nombre del producto al momento de hacer el pedido
    nombre_producto VARCHAR(100) NOT NULL,

    -- Cantidad comprada del producto
    cantidad INT NOT NULL,

    -- Precio unitario del producto
    precio_unitario DECIMAL(10,2) NOT NULL,

    -- Total de este detalle: cantidad por precio unitario
    subtotal DECIMAL(10,2) NOT NULL
);