package com.quickorder360.quickorder360.notificaciones.repository;

// Importamos el modelo Notificacion
import org.springframework.data.jpa.repository.JpaRepository;

import com.quickorder360.quickorder360.notificaciones.model.Notificacion;

// Repositorio para acceder a la tabla notificaciones
public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
}