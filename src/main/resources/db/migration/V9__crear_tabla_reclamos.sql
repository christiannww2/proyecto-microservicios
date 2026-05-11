-- Crea la tabla reclamos en la base de datos

CREATE TABLE reclamos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    pedido_id BIGINT NOT NULL,
    asunto VARCHAR(100) NOT NULL,
    descripcion VARCHAR(250) NOT NULL,
    estado VARCHAR(40) NOT NULL,
    fecha_reclamo DATE NOT NULL
);