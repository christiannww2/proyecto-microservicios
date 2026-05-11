package com.quickorder360.quickorder360.clientes.service;

// Importamos el modelo Cliente
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.quickorder360.quickorder360.clientes.model.Cliente;
import com.quickorder360.quickorder360.clientes.repository.ClienteRepository;

// Esta anotación indica que esta clase es un servicio de Spring
@Service
public class ClienteService {

    // Logger sirve para mostrar mensajes en consola cuando se ejecutan acciones
    private static final Logger logger = LoggerFactory.getLogger(ClienteService.class);

    // Creamos una variable del repositorio para acceder a la base de datos
    private final ClienteRepository clienteRepository;

    // Constructor que recibe el repositorio
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Método para listar todos los clientes
    public List<Cliente> listarClientes() {

        // Muestra un mensaje en consola
        logger.info("Listando todos los clientes");

        // Retorna todos los clientes guardados en la base de datos
        return clienteRepository.findAll();
    }

    // Método para buscar un cliente por id
    public Optional<Cliente> buscarClientePorId(Long id) {

        // Muestra en consola el id que se está buscando
        logger.info("Buscando cliente con id: {}", id);

        // Busca el cliente en la base de datos usando su id
        return clienteRepository.findById(id);
    }

    // Método para guardar un cliente nuevo
    public Cliente guardarCliente(Cliente cliente) {

        // Regla de negocio: no permitir dos clientes con el mismo correo
        if (clienteRepository.existsByCorreo(cliente.getCorreo())) {

            // Muestra una advertencia en consola
            logger.warn("No se pudo guardar. El correo ya existe: {}", cliente.getCorreo());

            // Retorna null para indicar que no se guardó el cliente
            return null;
        }

        // Muestra en consola que se guardará el cliente
        logger.info("Guardando cliente con correo: {}", cliente.getCorreo());

        // Guarda el cliente en la base de datos
        return clienteRepository.save(cliente);
    }

    // Método para actualizar un cliente existente
    public Optional<Cliente> actualizarCliente(Long id, Cliente datosNuevos) {

        // Busca el cliente por id
        Optional<Cliente> clienteBuscado = clienteRepository.findById(id);

        // Si no existe el cliente, retorna vacío
        if (clienteBuscado.isEmpty()) {

            // Muestra advertencia en consola
            logger.warn("No existe cliente con id: {}", id);

            // Retorna vacío porque no encontró el cliente
            return Optional.empty();
        }

        // Obtiene el cliente encontrado
        Cliente cliente = clienteBuscado.get();

        // Actualiza el nombre del cliente
        cliente.setNombre(datosNuevos.getNombre());

        // Actualiza el apellido del cliente
        cliente.setApellido(datosNuevos.getApellido());

        // Actualiza el correo del cliente
        cliente.setCorreo(datosNuevos.getCorreo());

        // Actualiza el teléfono del cliente
        cliente.setTelefono(datosNuevos.getTelefono());

        // Actualiza la dirección del cliente
        cliente.setDireccion(datosNuevos.getDireccion());

        // Muestra en consola que se actualizará el cliente
        logger.info("Actualizando cliente con id: {}", id);

        // Guarda los cambios en la base de datos
        Cliente clienteActualizado = clienteRepository.save(cliente);

        // Retorna el cliente actualizado dentro de un Optional
        return Optional.of(clienteActualizado);
    }

    // Método para eliminar un cliente por id
    public boolean eliminarCliente(Long id) {

        // Verifica si el cliente existe antes de eliminarlo
        if (!clienteRepository.existsById(id)) {

            // Muestra advertencia en consola
            logger.warn("No existe cliente para eliminar con id: {}", id);

            // Retorna false porque no se eliminó nada
            return false;
        }

        // Muestra en consola que se eliminará el cliente
        logger.info("Eliminando cliente con id: {}", id);

        // Elimina el cliente de la base de datos
        clienteRepository.deleteById(id);

        // Retorna true porque el cliente fue eliminado
        return true;
    }
}