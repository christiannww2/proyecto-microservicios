package com.quickorder360.quickorder360.pedidos.service;

// Importamos modelo y repositorio
import com.quickorder360.quickorder360.pedidos.model.Pedido;
import com.quickorder360.quickorder360.pedidos.repository.PedidoRepository;

// Importamos logs y servicio
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    // Logger para mostrar acciones en consola
    private static final Logger logger = LoggerFactory.getLogger(PedidoService.class);

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // Lista todos los pedidos
    public List<Pedido> listarPedidos() {
        logger.info("Listando pedidos");
        return pedidoRepository.findAll();
    }

    // Busca pedido por id
    public Optional<Pedido> buscarPedidoPorId(Long id) {
        logger.info("Buscando pedido con id: {}", id);
        return pedidoRepository.findById(id);
    }

    // Lista pedidos de un cliente
    public List<Pedido> listarPorCliente(Long clienteId) {
        logger.info("Listando pedidos del cliente: {}", clienteId);
        return pedidoRepository.findByClienteId(clienteId);
    }

    // Guarda un pedido nuevo
    public Pedido guardarPedido(Pedido pedido) {
        logger.info("Guardando pedido del cliente: {}", pedido.getClienteId());
        return pedidoRepository.save(pedido);
    }

    // Actualiza un pedido existente
    public Optional<Pedido> actualizarPedido(Long id, Pedido datos) {
        Optional<Pedido> buscado = pedidoRepository.findById(id);

        if (buscado.isEmpty()) {
            logger.warn("No existe pedido con id: {}", id);
            return Optional.empty();
        }

        Pedido pedido = buscado.get();

        pedido.setClienteId(datos.getClienteId());
        pedido.setFechaPedido(datos.getFechaPedido());
        pedido.setEstado(datos.getEstado());
        pedido.setTotal(datos.getTotal());
        pedido.setObservacion(datos.getObservacion());

        logger.info("Actualizando pedido con id: {}", id);
        return Optional.of(pedidoRepository.save(pedido));
    }

    // Elimina un pedido
    public boolean eliminarPedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            logger.warn("No existe pedido para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando pedido con id: {}", id);
        pedidoRepository.deleteById(id);
        return true;
    }
}