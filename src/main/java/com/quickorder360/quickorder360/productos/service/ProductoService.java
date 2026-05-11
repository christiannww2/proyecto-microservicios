package com.quickorder360.quickorder360.productos.service;

// Importamos modelo y repositorio
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.quickorder360.quickorder360.productos.model.Producto;
import com.quickorder360.quickorder360.productos.repository.ProductoRepository;

@Service
public class ProductoService {

    // Logger para mostrar acciones en consola
    private static final Logger logger = LoggerFactory.getLogger(ProductoService.class);

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Lista todos los productos
    public List<Producto> listarProductos() {
        logger.info("Listando productos");
        return productoRepository.findAll();
    }

    // Busca producto por id
    public Optional<Producto> buscarProductoPorId(Long id) {
        logger.info("Buscando producto con id: {}", id);
        return productoRepository.findById(id);
    }

    // Guarda un producto nuevo
    public Producto guardarProducto(Producto producto) {
        logger.info("Guardando producto: {}", producto.getNombre());
        return productoRepository.save(producto);
    }

    // Actualiza un producto existente
    public Optional<Producto> actualizarProducto(Long id, Producto datos) {
        Optional<Producto> buscado = productoRepository.findById(id);

        if (buscado.isEmpty()) {
            logger.warn("No existe producto con id: {}", id);
            return Optional.empty();
        }

        Producto producto = buscado.get();

        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setCategoria(datos.getCategoria());
        producto.setActivo(datos.getActivo());

        logger.info("Actualizando producto con id: {}", id);
        return Optional.of(productoRepository.save(producto));
    }

    // Elimina un producto
    public boolean eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            logger.warn("No existe producto para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando producto con id: {}", id);
        productoRepository.deleteById(id);
        return true;
    }
}