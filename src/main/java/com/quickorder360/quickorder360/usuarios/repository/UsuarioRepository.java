package com.quickorder360.quickorder360.usuarios.repository;

// Importamos el modelo Usuario
import com.quickorder360.quickorder360.usuarios.model.Usuario;

// JpaRepository entrega CRUD listo
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para trabajar con la tabla usuarios
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Revisa si ya existe un usuario con ese correo
    boolean existsByCorreo(String correo);
}