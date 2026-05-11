package com.quickorder360.quickorder360.reclamos.repository;

// Importamos el modelo Reclamo
import com.quickorder360.quickorder360.reclamos.model.Reclamo;

// JpaRepository entrega CRUD listo
import org.springframework.data.jpa.repository.JpaRepository;

// Importamos List para buscar reclamos por cliente
import java.util.List;

// Repositorio para trabajar con la tabla reclamos
public interface ReclamoRepository extends JpaRepository<Reclamo, Long> {

    // Busca reclamos asociados a un cliente
    List<Reclamo> findByClienteId(Long clienteId);
}