package com.quickorder360.quickorder360.detallepedido.service;

// Importamos el modelo DetallePedido
import com.quickorder360.quickorder360.detallepedido.model.DetallePedido;

// Importamos el repositorio para trabajar con la base de datos
import com.quickorder360.quickorder360.detallepedido.repository.DetallePedidoRepository;

// Importamos Logger para mostrar mensajes en consola
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Service indica que esta clase tendrá lógica de negocio
import org.springframework.stereotype.Service;

// Importamos List para devolver listas de detalles
import java.util.List;

// Importamos Optional para manejar datos que pueden existir o no
import java.util.Optional;

// Esta anotación indica que esta clase es un servicio de Spring
@Service
public class DetallePedidoService {

    // Logger sirve para mostrar mensajes en consola
    private static final Logger logger = LoggerFactory.getLogger(DetallePedidoService.class);

    // Repositorio usado para acceder a la base de datos
    private final DetallePedidoRepository detallePedidoRepository;

    // Constructor que recibe el repositorio
    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    // Método para listar todos los detalles de pedido
    public List<DetallePedido> listarDetalles() {

        // Muestra mensaje en consola
        logger.info("Listando todos los detalles de pedido");

        // Retorna todos los detalles guardados en la base de datos
        return detallePedidoRepository.findAll();
    }

    // Método para buscar un detalle por id
    public Optional<DetallePedido> buscarDetallePorId(Long id) {

        // Muestra en consola el id que se está buscando
        logger.info("Buscando detalle de pedido con id: {}", id);

        // Busca el detalle en la base de datos usando su id
        return detallePedidoRepository.findById(id);
    }

    // Método para listar los detalles de un pedido específico
    public List<DetallePedido> listarDetallesPorPedido(Long pedidoId) {

        // Muestra en consola el id del pedido
        logger.info("Listando detalles del pedido con id: {}", pedidoId);

        // Busca todos los detalles que tengan ese pedidoId
        return detallePedidoRepository.findByPedidoId(pedidoId);
    }

    // Método para guardar un nuevo detalle de pedido
    public DetallePedido guardarDetalle(DetallePedido detallePedido) {

        // Regla de negocio: no repetir el mismo producto dentro del mismo pedido
        if (detallePedidoRepository.existsByPedidoIdAndProductoId(
                detallePedido.getPedidoId(),
                detallePedido.getProductoId())) {

            // Muestra advertencia en consola
            logger.warn("El producto ya existe dentro del pedido");

            // Retorna null para indicar que no se guardó
            return null;
        }

        // Muestra mensaje en consola
        logger.info("Guardando detalle para el pedido: {}", detallePedido.getPedidoId());

        // Guarda el detalle en la base de datos
        return detallePedidoRepository.save(detallePedido);
    }

    // Método para actualizar un detalle existente
    public Optional<DetallePedido> actualizarDetalle(Long id, DetallePedido datosNuevos) {

        // Busca el detalle por id
        Optional<DetallePedido> detalleBuscado = detallePedidoRepository.findById(id);

        // Si no existe, retorna vacío
        if (detalleBuscado.isEmpty()) {

            // Muestra advertencia en consola
            logger.warn("No existe detalle de pedido con id: {}", id);

            // Retorna vacío porque no encontró el detalle
            return Optional.empty();
        }

        // Obtiene el detalle encontrado
        DetallePedido detalle = detalleBuscado.get();

        // Actualiza el id del pedido
        detalle.setPedidoId(datosNuevos.getPedidoId());

        // Actualiza el id del producto
        detalle.setProductoId(datosNuevos.getProductoId());

        // Actualiza el nombre del producto
        detalle.setNombreProducto(datosNuevos.getNombreProducto());

        // Actualiza la cantidad
        detalle.setCantidad(datosNuevos.getCantidad());

        // Actualiza el precio unitario
        detalle.setPrecioUnitario(datosNuevos.getPrecioUnitario());

        // Actualiza el subtotal
        detalle.setSubtotal(datosNuevos.getSubtotal());

        // Muestra mensaje en consola
        logger.info("Actualizando detalle de pedido con id: {}", id);

        // Guarda los cambios en la base de datos
        DetallePedido detalleActualizado = detallePedidoRepository.save(detalle);

        // Retorna el detalle actualizado dentro de un Optional
        return Optional.of(detalleActualizado);
    }

    // Método para eliminar un detalle por id
    public boolean eliminarDetalle(Long id) {

        // Verifica si el detalle existe antes de eliminarlo
        if (!detallePedidoRepository.existsById(id)) {

            // Muestra advertencia en consola
            logger.warn("No existe detalle de pedido para eliminar con id: {}", id);

            // Retorna false porque no eliminó nada
            return false;
        }

        // Muestra mensaje en consola
        logger.info("Eliminando detalle de pedido con id: {}", id);

        // Elimina el detalle de la base de datos
        detallePedidoRepository.deleteById(id);

        // Retorna true porque sí se eliminó
        return true;
    }
}