-- Crea la tabla notificaciones en la base de datos

CREATE TABLE notificaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    correo_destino VARCHAR(120) NOT NULL,
    asunto VARCHAR(100) NOT NULL,
    mensaje VARCHAR(250) NOT NULL,
    canal VARCHAR(40) NOT NULL,
    estado VARCHAR(40) NOT NULL,
    fecha_envio DATE NOT NULL
);