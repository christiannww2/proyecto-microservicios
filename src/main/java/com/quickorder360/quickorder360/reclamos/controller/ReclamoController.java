package com.quickorder360.quickorder360.reclamos.controller;

// Importamos modelo y servicio
import com.quickorder360.quickorder360.reclamos.model.Reclamo;
import com.quickorder360.quickorder360.reclamos.service.ReclamoService;

// Importamos validación y respuestas HTTP
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

// Importamos anotaciones REST
import org.springframework.web.bind.annotation.*;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reclamos")
public class ReclamoController {

    private final ReclamoService reclamoService;

    public ReclamoController(ReclamoService reclamoService) {
        this.reclamoService = reclamoService;
    }

    // GET: listar reclamos
    @GetMapping
    public ResponseEntity<List<Reclamo>> listarReclamos() {
        List<Reclamo> reclamos = reclamoService.listarReclamos();

        if (reclamos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(reclamos);
    }

    // GET: buscar reclamo por id
    @GetMapping("/{id}")
    public ResponseEntity<Reclamo> buscarReclamoPorId(@PathVariable Long id) {
        Optional<Reclamo> reclamo = reclamoService.buscarReclamoPorId(id);

        if (reclamo.isPresent()) {
            return ResponseEntity.ok(reclamo.get());
        }

        return ResponseEntity.notFound().build();
    }

    // GET: listar reclamos por cliente
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Reclamo>> listarPorCliente(@PathVariable Long clienteId) {
        List<Reclamo> reclamos = reclamoService.listarPorCliente(clienteId);

        if (reclamos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(reclamos);
    }

    // POST: crear reclamo
    @PostMapping
    public ResponseEntity<Reclamo> crearReclamo(@Valid @RequestBody Reclamo reclamo) {
        Reclamo guardado = reclamoService.guardarReclamo(reclamo);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // PUT: actualizar reclamo
    @PutMapping("/{id}")
    public ResponseEntity<Reclamo> actualizarReclamo(@PathVariable Long id, @Valid @RequestBody Reclamo reclamo) {
        Optional<Reclamo> actualizado = reclamoService.actualizarReclamo(id, reclamo);

        if (actualizado.isPresent()) {
            return ResponseEntity.ok(actualizado.get());
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE: eliminar reclamo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReclamo(@PathVariable Long id) {
        boolean eliminado = reclamoService.eliminarReclamo(id);

        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}