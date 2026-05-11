package com.quickorder360.quickorder360.inventario.controller;

// Importamos el modelo Inventario
import com.quickorder360.quickorder360.inventario.model.Inventario;

// Importamos el servicio de Inventario
import com.quickorder360.quickorder360.inventario.service.InventarioService;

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

// Importamos List para devolver listas de inventario
import java.util.List;

// Importamos Optional para manejar inventarios que pueden existir o no
import java.util.Optional;

// Indica que esta clase será un controlador REST
@RestController

// Ruta principal para todos los endpoints de inventario
@RequestMapping("/api/inventario")
public class InventarioController {

    // Variable del servicio para usar la lógica de negocio
    private final InventarioService inventarioService;

    // Constructor que recibe el servicio
    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    // Endpoint GET para listar todo el inventario
    @GetMapping
    public ResponseEntity<List<Inventario>> listarInventario() {

        // Llama al servicio para obtener todo el inventario
        List<Inventario> inventario = inventarioService.listarInventario();

        // Si no hay inventario, retorna 204 No Content
        if (inventario.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si hay inventario, retorna 200 OK con la lista
        return ResponseEntity.ok(inventario);
    }

    // Endpoint GET para buscar inventario por id
    @GetMapping("/{id}")
    public ResponseEntity<Inventario> buscarInventarioPorId(@PathVariable Long id) {

        // Busca el inventario usando el servicio
        Optional<Inventario> inventario = inventarioService.buscarInventarioPorId(id);

        // Si existe, retorna 200 OK
        if (inventario.isPresent()) {
            return ResponseEntity.ok(inventario.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint GET para buscar inventario por producto
    @GetMapping("/producto/{productoId}")
    public ResponseEntity<Inventario> buscarPorProductoId(@PathVariable Long productoId) {

        // Busca el inventario usando el id del producto
        Optional<Inventario> inventario = inventarioService.buscarPorProductoId(productoId);

        // Si existe, retorna 200 OK
        if (inventario.isPresent()) {
            return ResponseEntity.ok(inventario.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint POST para crear un inventario nuevo
    @PostMapping
    public ResponseEntity<Inventario> crearInventario(@Valid @RequestBody Inventario inventario) {

        // Guarda el inventario usando el servicio
        Inventario inventarioGuardado = inventarioService.guardarInventario(inventario);

        // Si retorna null, significa que el producto ya tenía inventario
        if (inventarioGuardado == null) {

            // Retorna 409 Conflict
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Si se guarda correctamente, retorna 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(inventarioGuardado);
    }

    // Endpoint PUT para actualizar inventario existente
    @PutMapping("/{id}")
    public ResponseEntity<Inventario> actualizarInventario(@PathVariable Long id,
                                                           @Valid @RequestBody Inventario inventario) {

        // Llama al servicio para actualizar el inventario
        Optional<Inventario> inventarioActualizado = inventarioService.actualizarInventario(id, inventario);

        // Si existe, retorna 200 OK con el inventario actualizado
        if (inventarioActualizado.isPresent()) {
            return ResponseEntity.ok(inventarioActualizado.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint DELETE para eliminar inventario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInventario(@PathVariable Long id) {

        // Llama al servicio para eliminar
        boolean eliminado = inventarioService.eliminarInventario(id);

        // Si se eliminó, retorna 204 No Content
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }
}