package com.quickorder360.quickorder360.notificaciones.controller;

// Importamos modelo y servicio
import com.quickorder360.quickorder360.notificaciones.model.Notificacion;
import com.quickorder360.quickorder360.notificaciones.service.NotificacionService;

// Importamos validación y respuestas HTTP
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

// Importamos anotaciones REST
import org.springframework.web.bind.annotation.*;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

// Controlador REST para notificaciones
@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    // GET: listar notificaciones
    @GetMapping
    public ResponseEntity<List<Notificacion>> listarNotificaciones() {
        List<Notificacion> notificaciones = notificacionService.listarNotificaciones();

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    // GET: buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<Notificacion> buscarNotificacionPorId(@PathVariable Long id) {
        Optional<Notificacion> notificacion = notificacionService.buscarNotificacionPorId(id);

        if (notificacion.isPresent()) {
            return ResponseEntity.ok(notificacion.get());
        }

        return ResponseEntity.notFound().build();
    }

    // POST: crear notificación
    @PostMapping
    public ResponseEntity<Notificacion> crearNotificacion(@Valid @RequestBody Notificacion notificacion) {
        Notificacion guardada = notificacionService.guardarNotificacion(notificacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    // PUT: actualizar notificación
    @PutMapping("/{id}")
    public ResponseEntity<Notificacion> actualizarNotificacion(@PathVariable Long id,
                                                               @Valid @RequestBody Notificacion notificacion) {
        Optional<Notificacion> actualizada = notificacionService.actualizarNotificacion(id, notificacion);

        if (actualizada.isPresent()) {
            return ResponseEntity.ok(actualizada.get());
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE: eliminar notificación
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarNotificacion(@PathVariable Long id) {
        boolean eliminada = notificacionService.eliminarNotificacion(id);

        if (eliminada) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}