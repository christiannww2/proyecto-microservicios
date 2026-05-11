package com.quickorder360.quickorder360.productos.repository;

// Importamos el modelo Producto
import com.quickorder360.quickorder360.productos.model.Producto;

// JpaRepository entrega CRUD listo
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para trabajar con la tabla productos
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}