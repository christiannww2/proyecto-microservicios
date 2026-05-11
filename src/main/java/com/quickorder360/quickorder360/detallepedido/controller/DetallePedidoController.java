package com.quickorder360.quickorder360.detallepedido.controller;

// Importamos el modelo DetallePedido
import com.quickorder360.quickorder360.detallepedido.model.DetallePedido;

// Importamos el servicio de DetallePedido
import com.quickorder360.quickorder360.detallepedido.service.DetallePedidoService;

// Permite validar los datos recibidos desde Postman
import jakarta.validation.Valid;

// Importamos códigos HTTP como CREATED y CONFLICT
import org.springframework.http.HttpStatus;

// ResponseEntity permite devolver respuestas HTTP controladas
import org.springframework.http.ResponseEntity;

// Importamos anotaciones para crear endpoints REST
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Importamos List para devolver listas de detalles
import java.util.List;

// Importamos Optional para manejar detalles que pueden existir o no
import java.util.Optional;

// Indica que esta clase será un controlador REST
@RestController

// Ruta principal para todos los endpoints de detalle pedido
@RequestMapping("/api/detalle-pedido")
public class DetallePedidoController {

    // Variable del servicio para usar la lógica de negocio
    private final DetallePedidoService detallePedidoService;

    // Constructor que recibe el servicio
    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    // Endpoint GET para listar todos los detalles de pedido
    @GetMapping
    public ResponseEntity<List<DetallePedido>> listarDetalles() {

        // Llama al servicio para obtener todos los detalles
        List<DetallePedido> detalles = detallePedidoService.listarDetalles();

        // Si no hay detalles, retorna 204 No Content
        if (detalles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si hay detalles, retorna 200 OK con la lista
        return ResponseEntity.ok(detalles);
    }

    // Endpoint GET para buscar un detalle por id
    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> buscarDetallePorId(@PathVariable Long id) {

        // Busca el detalle usando el servicio
        Optional<DetallePedido> detalle = detallePedidoService.buscarDetallePorId(id);

        // Si el detalle existe, retorna 200 OK con el detalle
        if (detalle.isPresent()) {
            return ResponseEntity.ok(detalle.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint GET para listar los detalles de un pedido específico
    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<DetallePedido>> listarDetallesPorPedido(@PathVariable Long pedidoId) {

        // Busca los detalles asociados a un pedido
        List<DetallePedido> detalles = detallePedidoService.listarDetallesPorPedido(pedidoId);

        // Si el pedido no tiene detalles, retorna 204 No Content
        if (detalles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si hay detalles, retorna 200 OK con la lista
        return ResponseEntity.ok(detalles);
    }

    // Endpoint POST para crear un nuevo detalle de pedido
    @PostMapping
    public ResponseEntity<DetallePedido> crearDetalle(@Valid @RequestBody DetallePedido detallePedido) {

        // Guarda el detalle usando el servicio
        DetallePedido detalleGuardado = detallePedidoService.guardarDetalle(detallePedido);

        // Si retorna null, significa que no cumplió una regla de negocio
        if (detalleGuardado == null) {

            // Retorna 409 Conflict
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Si se guarda correctamente, retorna 201 Created con el detalle creado
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleGuardado);
    }

    // Endpoint PUT para actualizar un detalle existente
    @PutMapping("/{id}")
    public ResponseEntity<DetallePedido> actualizarDetalle(@PathVariable Long id,
                                                           @Valid @RequestBody DetallePedido detallePedido) {

        // Llama al servicio para actualizar el detalle
        Optional<DetallePedido> detalleActualizado = detallePedidoService.actualizarDetalle(id, detallePedido);

        // Si el detalle existe, retorna 200 OK con los datos actualizados
        if (detalleActualizado.isPresent()) {
            return ResponseEntity.ok(detalleActualizado.get());
        }

        // Si no existe el detalle, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint DELETE para eliminar un detalle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalle(@PathVariable Long id) {

        // Llama al servicio para eliminar el detalle
        boolean eliminado = detallePedidoService.eliminarDetalle(id);

        // Si se eliminó correctamente, retorna 204 No Content
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        // Si no existe el detalle, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }
}