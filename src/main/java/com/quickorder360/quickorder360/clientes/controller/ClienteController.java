package com.quickorder360.quickorder360.clientes.controller;

// Importamos el modelo Cliente
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quickorder360.quickorder360.clientes.model.Cliente;
import com.quickorder360.quickorder360.clientes.service.ClienteService;

import jakarta.validation.Valid;

// Indica que esta clase será un controlador REST
@RestController

// Ruta principal para todos los endpoints de clientes
@RequestMapping("/api/clientes")
public class ClienteController {

    // Variable del servicio para usar la lógica de negocio
    private final ClienteService clienteService;

    // Constructor que recibe el servicio
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Endpoint GET para listar todos los clientes
    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {

        // Llama al servicio para obtener todos los clientes
        List<Cliente> clientes = clienteService.listarClientes();

        // Si no hay clientes, retorna 204 No Content
        if (clientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si hay clientes, retorna 200 OK con la lista
        return ResponseEntity.ok(clientes);
    }

    // Endpoint GET para buscar un cliente por id
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Long id) {

        // Busca el cliente usando el servicio
        Optional<Cliente> cliente = clienteService.buscarClientePorId(id);

        // Si el cliente existe, retorna 200 OK con el cliente
        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }

        // Si no existe, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint POST para crear un cliente nuevo
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@Valid @RequestBody Cliente cliente) {

        // Guarda el cliente usando el servicio
        Cliente clienteGuardado = clienteService.guardarCliente(cliente);

        // Si retorna null, significa que el correo ya existe
        if (clienteGuardado == null) {

            // Retorna 409 Conflict porque el correo está repetido
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Si se guarda correctamente, retorna 201 Created con el cliente creado
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteGuardado);
    }

    // Endpoint PUT para actualizar un cliente existente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Long id, @Valid @RequestBody Cliente cliente) {

        // Llama al servicio para actualizar el cliente
        Optional<Cliente> clienteActualizado = clienteService.actualizarCliente(id, cliente);

        // Si el cliente existe, retorna 200 OK con los datos actualizados
        if (clienteActualizado.isPresent()) {
            return ResponseEntity.ok(clienteActualizado.get());
        }

        // Si no existe el cliente, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }

    // Endpoint DELETE para eliminar un cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {

        // Llama al servicio para eliminar el cliente
        boolean eliminado = clienteService.eliminarCliente(id);

        // Si se eliminó correctamente, retorna 204 No Content
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        // Si no existe el cliente, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }
}