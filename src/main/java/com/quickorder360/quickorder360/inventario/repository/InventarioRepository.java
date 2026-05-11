package com.quickorder360.quickorder360.inventario.repository;

// Importamos el modelo Inventario
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickorder360.quickorder360.inventario.model.Inventario;

// Esta interfaz se encarga de comunicarse con la tabla inventario en MySQL
public interface InventarioRepository extends JpaRepository<Inventario, Long> {

    // Busca un registro de inventario por el id del producto
    Optional<Inventario> findByProductoId(Long productoId);

    // Verifica si ya existe inventario para ese producto
    boolean existsByProductoId(Long productoId);
}