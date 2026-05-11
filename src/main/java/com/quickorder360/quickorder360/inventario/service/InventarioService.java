package com.quickorder360.quickorder360.inventario.service;

// Importamos el modelo Inventario
import com.quickorder360.quickorder360.inventario.model.Inventario;

// Importamos el repositorio para trabajar con la base de datos
import com.quickorder360.quickorder360.inventario.repository.InventarioRepository;

// Importamos Logger para mostrar mensajes en consola
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Service indica que esta clase tendrá lógica de negocio
import org.springframework.stereotype.Service;

// Importamos List para devolver listas de inventario
import java.util.List;

// Importamos Optional para manejar búsquedas que pueden encontrar o no un inventario
import java.util.Optional;

// Esta anotación indica que esta clase es un servicio de Spring
@Service
public class InventarioService {

    // Logger sirve para mostrar mensajes en consola
    private static final Logger logger = LoggerFactory.getLogger(InventarioService.class);

    // Repositorio usado para acceder a la base de datos
    private final InventarioRepository inventarioRepository;

    // Constructor que recibe el repositorio
    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    // Método para listar todos los registros de inventario
    public List<Inventario> listarInventario() {

        // Muestra mensaje en consola
        logger.info("Listando inventario");

        // Retorna todo el inventario guardado en la base de datos
        return inventarioRepository.findAll();
    }

    // Método para buscar inventario por id
    public Optional<Inventario> buscarInventarioPorId(Long id) {

        // Muestra en consola el id que se está buscando
        logger.info("Buscando inventario con id: {}", id);

        // Busca el inventario por id
        return inventarioRepository.findById(id);
    }

    // Método para buscar inventario por producto
    public Optional<Inventario> buscarPorProductoId(Long productoId) {

        // Muestra en consola el producto que se está buscando
        logger.info("Buscando inventario del producto: {}", productoId);

        // Busca el inventario usando el id del producto
        return inventarioRepository.findByProductoId(productoId);
    }

    // Método para guardar un nuevo inventario
    public Inventario guardarInventario(Inventario inventario) {

        // Regla de negocio: un producto no puede tener dos registros de inventario
        if (inventarioRepository.existsByProductoId(inventario.getProductoId())) {

            // Muestra advertencia en consola
            logger.warn("Ya existe inventario para el producto: {}", inventario.getProductoId());

            // Retorna null para indicar que no se guardó
            return null;
        }

        // Calcula el estado según el stock
        calcularEstado(inventario);

        // Muestra mensaje en consola
        logger.info("Guardando inventario del producto: {}", inventario.getProductoId());

        // Guarda el inventario en la base de datos
        return inventarioRepository.save(inventario);
    }

    // Método para actualizar un inventario existente
    public Optional<Inventario> actualizarInventario(Long id, Inventario datosNuevos) {

        // Busca el inventario por id
        Optional<Inventario> inventarioBuscado = inventarioRepository.findById(id);

        // Si no existe, retorna vacío
        if (inventarioBuscado.isEmpty()) {

            // Muestra advertencia en consola
            logger.warn("No existe inventario con id: {}", id);

            // Retorna vacío porque no encontró inventario
            return Optional.empty();
        }

        // Obtiene el inventario encontrado
        Inventario inventario = inventarioBuscado.get();

        // Actualiza el id del producto
        inventario.setProductoId(datosNuevos.getProductoId());

        // Actualiza el nombre del producto
        inventario.setNombreProducto(datosNuevos.getNombreProducto());

        // Actualiza el stock actual
        inventario.setStockActual(datosNuevos.getStockActual());

        // Actualiza el stock mínimo
        inventario.setStockMinimo(datosNuevos.getStockMinimo());

        // Actualiza la ubicación
        inventario.setUbicacion(datosNuevos.getUbicacion());

        // Calcula nuevamente el estado según el stock
        calcularEstado(inventario);

        // Muestra mensaje en consola
        logger.info("Actualizando inventario con id: {}", id);

        // Guarda los cambios en la base de datos
        Inventario inventarioActualizado = inventarioRepository.save(inventario);

        // Retorna el inventario actualizado
        return Optional.of(inventarioActualizado);
    }

    // Método para eliminar un inventario
    public boolean eliminarInventario(Long id) {

        // Verifica si el inventario existe antes de eliminar
        if (!inventarioRepository.existsById(id)) {

            // Muestra advertencia en consola
            logger.warn("No existe inventario para eliminar con id: {}", id);

            // Retorna false porque no eliminó nada
            return false;
        }

        // Muestra mensaje en consola
        logger.info("Eliminando inventario con id: {}", id);

        // Elimina el inventario de la base de datos
        inventarioRepository.deleteById(id);

        // Retorna true porque sí se eliminó
        return true;
    }

    // Método privado para calcular el estado del inventario
    private void calcularEstado(Inventario inventario) {

        // Si el stock es cero, queda sin stock
        if (inventario.getStockActual() == 0) {
            inventario.setEstado("SIN_STOCK");

        // Si el stock actual es menor o igual al mínimo, queda como bajo stock
        } else if (inventario.getStockActual() <= inventario.getStockMinimo()) {
            inventario.setEstado("BAJO_STOCK");

        // Si tiene stock suficiente, queda disponible
        } else {
            inventario.setEstado("DISPONIBLE");
        }
    }
}