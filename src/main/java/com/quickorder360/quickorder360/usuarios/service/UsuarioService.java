package com.quickorder360.quickorder360.usuarios.service;

// Importamos modelo y repositorio
import com.quickorder360.quickorder360.usuarios.model.Usuario;
import com.quickorder360.quickorder360.usuarios.repository.UsuarioRepository;

// Importamos logs y servicio
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// Importamos listas y Optional
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    // Logger para ver acciones en consola
    private static final Logger logger = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Lista todos los usuarios
    public List<Usuario> listarUsuarios() {
        logger.info("Listando usuarios");
        return usuarioRepository.findAll();
    }

    // Busca usuario por id
    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        logger.info("Buscando usuario con id: {}", id);
        return usuarioRepository.findById(id);
    }

    // Guarda un usuario nuevo
    public Usuario guardarUsuario(Usuario usuario) {

        // Regla: no repetir correo
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            logger.warn("Correo de usuario repetido");
            return null;
        }

        logger.info("Guardando usuario: {}", usuario.getCorreo());
        return usuarioRepository.save(usuario);
    }

    // Actualiza un usuario existente
    public Optional<Usuario> actualizarUsuario(Long id, Usuario datos) {
        Optional<Usuario> buscado = usuarioRepository.findById(id);

        if (buscado.isEmpty()) {
            logger.warn("No existe usuario con id: {}", id);
            return Optional.empty();
        }

        Usuario usuario = buscado.get();

        usuario.setNombre(datos.getNombre());
        usuario.setCorreo(datos.getCorreo());
        usuario.setContrasena(datos.getContrasena());
        usuario.setRol(datos.getRol());
        usuario.setActivo(datos.getActivo());

        logger.info("Actualizando usuario con id: {}", id);
        return Optional.of(usuarioRepository.save(usuario));
    }

    // Elimina un usuario
    public boolean eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            logger.warn("No existe usuario para eliminar con id: {}", id);
            return false;
        }

        logger.info("Eliminando usuario con id: {}", id);
        usuarioRepository.deleteById(id);
        return true;
    }
}