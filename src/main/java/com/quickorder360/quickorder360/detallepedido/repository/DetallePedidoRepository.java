package com.quickorder360.quickorder360.detallepedido.repository;

// Importamos el modelo DetallePedido
import com.quickorder360.quickorder360.detallepedido.model.DetallePedido;

// JpaRepository entrega métodos CRUD listos
import org.springframework.data.jpa.repository.JpaRepository;

// Importamos List para buscar varios detalles de un mismo pedido
import java.util.List;

// Esta interfaz se encarga de comunicarse con la tabla detalle_pedido en MySQL
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    // Busca todos los detalles que pertenezcan a un pedido específico
    List<DetallePedido> findByPedidoId(Long pedidoId);

    // Verifica si un producto ya existe dentro de un pedido
    boolean existsByPedidoIdAndProductoId(Long pedidoId, Long productoId);
}