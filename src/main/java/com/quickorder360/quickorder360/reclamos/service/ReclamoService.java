package com.quickorder360.quickorder360.reclamos.service;

// Importamos modelo y repositorio
import com.quickorder360.quickorder360.reclamos.model.Reclamo;
import com.quickorder360.quickorder360.reclamos.repository.ReclamoRepository;

// Importamos logs y servicio
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

@Service
public class ReclamoService {

    // Logger para ver acciones en consola
    private static final Logger logger = LoggerFactory.getLogger(ReclamoService.class);

    private final ReclamoRepository reclamoRepository;

    public ReclamoService(ReclamoRepository reclamoRepository) {
        this.reclamoRepository = reclamoRepository;
    }

    // Lista todos los reclamos
    public List<Reclamo> listarReclamos() {
        logger.info("Listando reclamos");
        return reclamoRepository.findAll();
    }

    // Busca reclamo por id
    public Optional<Reclamo> buscarReclamoPorId(Long id) {
        logger.info("Buscando reclamo con id: {}", id);
        return reclamoRepository.findById(id);
    }

    // Lista reclamos por cliente
    public List<Reclamo> listarPorCliente(Long clienteId) {
        logger.info("Listando reclamos del cliente: {}", clienteId);
        return reclamoRepository.findByClienteId(clienteId);
    }

    // Guarda un reclamo nuevo
    public Reclamo guardarReclamo(Reclamo reclamo) {
        logger.info("Guardando reclamo del cliente: {}", reclamo.getClienteId());
        return reclamoRepository.save(reclamo);
    }

    // Actualiza un reclamo existente
    public Optional<Reclamo> actualizarReclamo(Long id, Reclamo datos) {
        Optional<Reclamo> buscado = reclamoRepository.findById(id);

        if (buscado.isEmpty()) {
            logger.warn("No existe reclamo con id: {}", id);
            return Optional.empty();
        }

        Reclamo reclamo = buscado.get();

        reclamo.setClienteId(datos.getClienteId());
        reclamo.setPedidoId(datos.getPedidoId());
        reclamo.setAsunto(datos.getAsunto());
        reclamo.setDescripcion(datos.getDescripcion());
        reclamo.setEstado(datos.getEstado());
        reclamo.setFechaReclamo(datos.getFechaReclamo());

        logger.info("Actualizando reclamo con id: {}", id);
        return Optional.of(reclamoRepository.save(reclamo));
    }

    // Elimina un reclamo
    public boolean eliminarReclamo(Long id) {
        if (!reclamoRepository.existsById(id)) {
            logger.warn("No existe reclamo para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando reclamo con id: {}", id);
        reclamoRepository.deleteById(id);
        return true;
    }
}