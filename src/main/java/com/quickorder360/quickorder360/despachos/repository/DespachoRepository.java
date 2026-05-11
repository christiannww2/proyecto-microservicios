package com.quickorder360.quickorder360.despachos.repository;

// Importamos el modelo Despacho
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickorder360.quickorder360.despachos.model.Despacho;

// Esta interfaz se encarga de comunicarse con la tabla despachos en MySQL
public interface DespachoRepository extends JpaRepository<Despacho, Long> {

    // Busca un despacho por su número de seguimiento
    Optional<Despacho> findByNumeroSeguimiento(String numeroSeguimiento);

    // Verifica si ya existe un despacho con ese número de seguimiento
    boolean existsByNumeroSeguimiento(String numeroSeguimiento);
}