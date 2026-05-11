package com.quickorder360.quickorder360.pedidos.repository;

// Importamos el modelo Pedido
import com.quickorder360.quickorder360.pedidos.model.Pedido;

// JpaRepository entrega CRUD listo
import org.springframework.data.jpa.repository.JpaRepository;

// Importamos List para buscar pedidos por cliente
import java.util.List;

// Repositorio para trabajar con la tabla pedidos
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Busca pedidos asociados a un cliente
    List<Pedido> findByClienteId(Long clienteId);
}