package com.quickorder360.quickorder360.notificaciones.model;

// Importamos LocalDate para manejar fechas
import java.time.LocalDate;

// Importamos JPA para conectar esta clase con MySQL
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Importamos validaciones básicas
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Esta clase será una tabla en la base de datos
@Entity
@Table(name = "notificaciones")
public class Notificacion {

    // Id principal autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Id del cliente que recibe la notificación
    @NotNull(message = "El id del cliente es obligatorio")
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    // Correo al que se enviará la notificación
    @NotBlank(message = "El correo destino es obligatorio")
    @Email(message = "El correo debe tener formato válido")
    @Size(max = 120)
    @Column(name = "correo_destino", nullable = false, length = 120)
    private String correoDestino;

    // Asunto de la notificación
    @NotBlank(message = "El asunto es obligatorio")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String asunto;

    // Mensaje de la notificación
    @NotBlank(message = "El mensaje es obligatorio")
    @Size(max = 250)
    @Column(nullable = false, length = 250)
    private String mensaje;

    // Canal de envío: EMAIL, SMS o APP
    @NotBlank(message = "El canal es obligatorio")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String canal;

    // Estado: PENDIENTE, ENVIADA o FALLIDA
    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String estado;

    // Fecha de envío de la notificación
    @NotNull(message = "La fecha de envío es obligatoria")
    @Column(name = "fecha_envio", nullable = false)
    private LocalDate fechaEnvio;

    // Constructor vacío obligatorio para JPA
    public Notificacion() {
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getCorreoDestino() {
        return correoDestino;
    }

    public void setCorreoDestino(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDate fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }
}