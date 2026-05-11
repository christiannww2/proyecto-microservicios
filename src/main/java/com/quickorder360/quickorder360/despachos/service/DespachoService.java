package com.quickorder360.quickorder360.despachos.service;

// Importamos el modelo Despacho
import com.quickorder360.quickorder360.despachos.model.Despacho;

// Importamos el repositorio para trabajar con la base de datos
import com.quickorder360.quickorder360.despachos.repository.DespachoRepository;

// Importamos Logger para mostrar mensajes en consola
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Service indica que esta clase tendrá lógica de negocio
import org.springframework.stereotype.Service;

// Importamos List para devolver listas de despachos
import java.util.List;

// Importamos Optional para manejar búsquedas que pueden encontrar o no un despacho
import java.util.Optional;

// Esta anotación indica que esta clase es un servicio de Spring
@Service
public class DespachoService {

    // Logger sirve para mostrar mensajes en consola
    private static final Logger logger = LoggerFactory.getLogger(DespachoService.class);

    // Repositorio usado para acceder a la base de datos
    private final DespachoRepository despachoRepository;

    // Constructor que recibe el repositorio
    public DespachoService(DespachoRepository despachoRepository) {
        this.despachoRepository = despachoRepository;
    }

    // Método para listar todos los despachos
    public List<Despacho> listarDespachos() {

        // Muestra mensaje en consola
        logger.info("Listando todos los despachos");

        // Retorna todos los despachos guardados en la base de datos
        return despachoRepository.findAll();
    }

    // Método para buscar un despacho por id
    public Optional<Despacho> buscarDespachoPorId(Long id) {

        // Muestra en consola el id que se está buscando
        logger.info("Buscando despacho con id: {}", id);

        // Busca el despacho en la base de datos
        return despachoRepository.findById(id);
    }

    // Método para guardar un nuevo despacho
    public Despacho guardarDespacho(Despacho despacho) {

        // Regla de negocio: solo se puede crear despacho si el pago está aprobado
        if (!despacho.getEstadoPago().equalsIgnoreCase("APROBADO")) {

            // Muestra advertencia en consola
            logger.warn("No se puede crear despacho porque el pago no está aprobado");

            // Retorna null para indicar que no se guardó
            return null;
        }

        // Regla de negocio: no permitir número de seguimiento repetido
        if (despachoRepository.existsByNumeroSeguimiento(despacho.getNumeroSeguimiento())) {

            // Muestra advertencia en consola
            logger.warn("No se puede crear despacho. Número de seguimiento repetido: {}", despacho.getNumeroSeguimiento());

            // Retorna null para indicar que no se guardó
            return null;
        }

        // Muestra en consola que se guardará el despacho
        logger.info("Guardando despacho para el pedido: {}", despacho.getPedidoId());

        // Guarda el despacho en la base de datos
        return despachoRepository.save(despacho);
    }

    // Método para actualizar un despacho existente
    public Optional<Despacho> actualizarDespacho(Long id, Despacho datosNuevos) {

        // Busca el despacho por id
        Optional<Despacho> despachoBuscado = despachoRepository.findById(id);

        // Si no existe, retorna vacío
        if (despachoBuscado.isEmpty()) {

            // Muestra advertencia en consola
            logger.warn("No existe despacho con id: {}", id);

            // Retorna vacío porque no encontró el despacho
            return Optional.empty();
        }

        // Obtiene el despacho encontrado
        Despacho despacho = despachoBuscado.get();

        // Actualiza el id del pedido
        despacho.setPedidoId(datosNuevos.getPedidoId());

        // Actualiza la dirección de entrega
        despacho.setDireccionEntrega(datosNuevos.getDireccionEntrega());

        // Actualiza la empresa de transporte
        despacho.setEmpresaTransporte(datosNuevos.getEmpresaTransporte());

        // Actualiza el número de seguimiento
        despacho.setNumeroSeguimiento(datosNuevos.getNumeroSeguimiento());

        // Actualiza el estado del despacho
        despacho.setEstado(datosNuevos.getEstado());

        // Actualiza el estado del pago
        despacho.setEstadoPago(datosNuevos.getEstadoPago());

        // Actualiza la fecha estimada de entrega
        despacho.setFechaEstimadaEntrega(datosNuevos.getFechaEstimadaEntrega());

        // Muestra en consola que se actualizará el despacho
        logger.info("Actualizando despacho con id: {}", id);

        // Guarda los cambios en la base de datos
        Despacho despachoActualizado = despachoRepository.save(despacho);

        // Retorna el despacho actualizado dentro de un Optional
        return Optional.of(despachoActualizado);
    }

    // Método para eliminar un despacho por id
    public boolean eliminarDespacho(Long id) {

        // Verifica si el despacho existe antes de eliminarlo
        if (!despachoRepository.existsById(id)) {

            // Muestra advertencia en consola
            logger.warn("No existe despacho para eliminar con id: {}", id);

            // Retorna false porque no eliminó nada
            return false;
        }

        // Muestra en consola que se eliminará el despacho
        logger.info("Eliminando despacho con id: {}", id);

        // Elimina el despacho de la base de datos
        despachoRepository.deleteById(id);

        // Retorna true porque sí se eliminó
        return true;
    }
}