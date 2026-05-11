package com.quickorder360.quickorder360.pedidos.model;

// Importamos BigDecimal para manejar montos y LocalDate para fechas
import java.math.BigDecimal;
import java.time.LocalDate;

// Importamos JPA para conectar esta clase con MySQL
import jakarta.persistence.*;

// Importamos validaciones básicas
import jakarta.validation.constraints.*;

// Esta clase representa la tabla pedidos
@Entity
@Table(name = "pedidos")
public class Pedido {

    // Id principal del pedido
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cliente que realizó el pedido
    @NotNull(message = "El id del cliente es obligatorio")
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    // Fecha en que se creó el pedido
    @NotNull(message = "La fecha del pedido es obligatoria")
    @Column(name = "fecha_pedido", nullable = false)
    private LocalDate fechaPedido;

    // Estado del pedido: PENDIENTE, PAGADO, ENVIADO o CANCELADO
    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 40)
    private String estado;

    // Total del pedido
    @NotNull(message = "El total es obligatorio")
    @Positive(message = "El total debe ser mayor que cero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    // Observación opcional del pedido
    @Size(max = 200, message = "La observación no puede superar los 200 caracteres")
    @Column(length = 200)
    private String observacion;

    // Constructor vacío obligatorio para JPA
    public Pedido() {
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

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}