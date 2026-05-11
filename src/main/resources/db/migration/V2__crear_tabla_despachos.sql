-- Este archivo lo ejecuta Flyway automáticamente al iniciar el proyecto
-- Sirve para crear la tabla despachos en la base de datos

CREATE TABLE despachos (

    -- Identificador único del despacho
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Id del pedido asociado al despacho
    pedido_id BIGINT NOT NULL,

    -- Dirección donde se entregará el pedido
    direccion_entrega VARCHAR(150) NOT NULL,

    -- Empresa encargada del despacho
    empresa_transporte VARCHAR(100) NOT NULL,

    -- Número de seguimiento del despacho
    numero_seguimiento VARCHAR(80) NOT NULL UNIQUE,

    -- Estado actual del despacho
    estado VARCHAR(40) NOT NULL,

    -- Estado del pago relacionado al pedido
    estado_pago VARCHAR(40) NOT NULL,

    -- Fecha estimada de entrega
    fecha_estimada_entrega DATE NOT NULL
);