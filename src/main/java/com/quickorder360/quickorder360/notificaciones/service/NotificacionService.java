package com.quickorder360.quickorder360.notificaciones.service;

// Importamos modelo y repositorio
import com.quickorder360.quickorder360.notificaciones.model.Notificacion;
import com.quickorder360.quickorder360.notificaciones.repository.NotificacionRepository;

// Importamos logs y servicio
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

// Clase donde va la lógica de negocio
@Service
public class NotificacionService {

    // Logger para mostrar mensajes en consola
    private static final Logger logger = LoggerFactory.getLogger(NotificacionService.class);

    private final NotificacionRepository notificacionRepository;

    public NotificacionService(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    // Lista todas las notificaciones
    public List<Notificacion> listarNotificaciones() {
        logger.info("Listando notificaciones");
        return notificacionRepository.findAll();
    }

    // Busca una notificación por id
    public Optional<Notificacion> buscarNotificacionPorId(Long id) {
        logger.info("Buscando notificación con id: {}", id);
        return notificacionRepository.findById(id);
    }

    // Guarda una nueva notificación
    public Notificacion guardarNotificacion(Notificacion notificacion) {
        logger.info("Guardando notificación para cliente: {}", notificacion.getClienteId());
        return notificacionRepository.save(notificacion);
    }

    // Actualiza una notificación existente
    public Optional<Notificacion> actualizarNotificacion(Long id, Notificacion datosNuevos) {
        Optional<Notificacion> buscada = notificacionRepository.findById(id);

        if (buscada.isEmpty()) {
            logger.warn("No existe notificación con id: {}", id);
            return Optional.empty();
        }

        Notificacion notificacion = buscada.get();

        notificacion.setClienteId(datosNuevos.getClienteId());
        notificacion.setCorreoDestino(datosNuevos.getCorreoDestino());
        notificacion.setAsunto(datosNuevos.getAsunto());
        notificacion.setMensaje(datosNuevos.getMensaje());
        notificacion.setCanal(datosNuevos.getCanal());
        notificacion.setEstado(datosNuevos.getEstado());
        notificacion.setFechaEnvio(datosNuevos.getFechaEnvio());

        logger.info("Actualizando notificación con id: {}", id);
        return Optional.of(notificacionRepository.save(notificacion));
    }

    // Elimina una notificación
    public boolean eliminarNotificacion(Long id) {
        if (!notificacionRepository.existsById(id)) {
            logger.warn("No existe notificación para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando notificación con id: {}", id);
        notificacionRepository.deleteById(id);
        return true;
    }
}