package com.quickorder360.quickorder360.despachos.controller;

// Importamos el modelo Despacho
import com.quickorder360.quickorder360.despachos.model.Despacho;

// Importamos el servicio de Despacho
import com.quickorder360.quickorder360.despachos.service.DespachoService;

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

// Importamos List para devolver listas de despachos
import java.util.List;

// Importamos Optional para manejar despachos que pueden existir o no
import java.util.Optional;

// Indica que esta clase será un controlador REST
@RestController

// Ruta principal para todos los endpoints de despachos
@RequestMapping("/api/despachos")
public class DespachoController {

    // Variable del servicio para usar la lógica de negocio
    private final DespachoService despachoService;

    // Constructor que recibe el servicio
    public DespachoController(DespachoService despachoService) {
        this.despachoService = despachoService;
    }

    // Endpoint GET para listar todos los despachos
    @GetMapping
    public ResponseEntity<List<Despacho>> listarDespachos() {

        // Llama al servicio para obtener todos los despachos
        List<Despacho> despachos = despachoService.listarDespachos();

        // Si no hay despachos, retorna 204 No Content
        if (despachos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si hay despachos, retorna 200 OK con la lista
        return ResponseEntity.ok(despachos);
    }

    // Endpoint GET para buscar un despacho por id
    @GetMapping("/{id}")
    public ResponseEntity<Despacho> buscarDespachoPorId(@PathVariable Long id) {

        // Busca el despacho usando el servicio
        Optional<Despacho> despacho = despachoService.buscarDespachoPorId(id);

        // Si el despacho existe, retorna 200 OK con el despacho
        if (despacho.isPresent()) {
            return ResponseEntity.ok(despacho.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint POST para crear un nuevo despacho
    @PostMapping
    public ResponseEntity<Despacho> crearDespacho(@Valid @RequestBody Despacho despacho) {

        // Guarda el despacho usando el servicio
        Despacho despachoGuardado = despachoService.guardarDespacho(despacho);

        // Si retorna null, significa que no cumplió una regla de negocio
        if (despachoGuardado == null) {

            // Retorna 409 Conflict
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Si se guarda correctamente, retorna 201 Created con el despacho creado
        return ResponseEntity.status(HttpStatus.CREATED).body(despachoGuardado);
    }

    // Endpoint PUT para actualizar un despacho existente
    @PutMapping("/{id}")
    public ResponseEntity<Despacho> actualizarDespacho(@PathVariable Long id, @Valid @RequestBody Despacho despacho) {

        // Llama al servicio para actualizar el despacho
        Optional<Despacho> despachoActualizado = despachoService.actualizarDespacho(id, despacho);

        // Si el despacho existe, retorna 200 OK con los datos actualizados
        if (despachoActualizado.isPresent()) {
            return ResponseEntity.ok(despachoActualizado.get());
        }

        // Si no existe el despacho, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint DELETE para eliminar un despacho
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDespacho(@PathVariable Long id) {

        // Llama al servicio para eliminar el despacho
        boolean eliminado = despachoService.eliminarDespacho(id);

        // Si se eliminó correctamente, retorna 204 No Content
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        // Si no existe el despacho, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }
}