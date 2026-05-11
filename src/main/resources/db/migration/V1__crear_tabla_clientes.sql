-- Este archivo lo ejecuta Flyway automáticamente al iniciar el proyecto
-- Sirve para crear la tabla clientes en la base de datos

CREATE TABLE clientes (

    -- Identificador único del cliente
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Nombre del cliente
    nombre VARCHAR(80) NOT NULL,

    -- Apellido del cliente
    apellido VARCHAR(80) NOT NULL,

    -- Correo único del cliente
    correo VARCHAR(120) NOT NULL UNIQUE,

    -- Teléfono del cliente
    telefono VARCHAR(20) NOT NULL,

    -- Dirección del cliente
    direccion VARCHAR(150) NOT NULL
);