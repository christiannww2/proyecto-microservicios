-- Crea la tabla pedidos en la base de datos

CREATE TABLE pedidos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    fecha_pedido DATE NOT NULL,
    estado VARCHAR(40) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    observacion VARCHAR(200)
);