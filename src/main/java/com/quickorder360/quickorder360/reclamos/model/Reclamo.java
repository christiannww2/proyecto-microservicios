package com.quickorder360.quickorder360.reclamos.model;

// Importamos LocalDate para manejar fechas
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Esta clase representa la tabla reclamos
@Entity
@Table(name = "reclamos")
public class Reclamo {

    // Id principal del reclamo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cliente que realiza el reclamo
    @NotNull(message = "El id del cliente es obligatorio")
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    // Pedido asociado al reclamo
    @NotNull(message = "El id del pedido es obligatorio")
    @Column(name = "pedido_id", nullable = false)
    private Long pedidoId;

    // Asunto del reclamo
    @NotBlank(message = "El asunto es obligatorio")
    @Column(nullable = false, length = 100)
    private String asunto;

    // Descripción del problema
    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false, length = 250)
    private String descripcion;

    // Estado del reclamo: ABIERTO, EN_REVISION o CERRADO
    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 40)
    private String estado;

    // Fecha en que se creó el reclamo
    @NotNull(message = "La fecha del reclamo es obligatoria")
    @Column(name = "fecha_reclamo", nullable = false)
    private LocalDate fechaReclamo;

    // Constructor vacío obligatorio para JPA
    public Reclamo() {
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

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(LocalDate fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }
}