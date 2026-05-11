package com.quickorder360.quickorder360.pagos.repository;

// Importamos el modelo Pago
import com.quickorder360.quickorder360.pagos.model.Pago;

// JpaRepository entrega CRUD listo
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para trabajar con la tabla pagos
public interface PagoRepository extends JpaRepository<Pago, Long> {

    // Revisa si ya existe un código de transacción
    boolean existsByCodigoTransaccion(String codigoTransaccion);
}