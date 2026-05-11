package com.quickorder360.quickorder360.clientes.repository;

// Importamos el modelo Cliente para que el repositorio sepa con qué entidad trabajará
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickorder360.quickorder360.clientes.model.Cliente;

// Esta interfaz se encarga de conectarse con la tabla clientes en MySQL
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Busca un cliente usando su correo
    Optional<Cliente> findByCorreo(String correo);

    // Revisa si ya existe un cliente con ese correo
    boolean existsByCorreo(String correo);
}