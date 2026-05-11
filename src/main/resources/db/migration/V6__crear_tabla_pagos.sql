-- Crea la tabla pagos en la base de datos

CREATE TABLE pagos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT NOT NULL,
    monto_total DECIMAL(10,2) NOT NULL,
    metodo_pago VARCHAR(50) NOT NULL,
    estado VARCHAR(40) NOT NULL,
    codigo_transaccion VARCHAR(100) NOT NULL UNIQUE,
    fecha_pago DATE NOT NULL
);