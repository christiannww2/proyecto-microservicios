package com.quickorder360.quickorder360.despachos.model;

// Importamos LocalDate para manejar fechas
import java.time.LocalDate;

// Importamos anotaciones de JPA para conectar esta clase con la tabla despachos
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Importamos validaciones para controlar los datos que llegan desde Postman
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Indica que esta clase será una entidad de base de datos
@Entity

// Indica que esta entidad usará la tabla llamada "despachos"
@Table(name = "despachos")
public class Despacho {

    // Este campo será la clave primaria de la tabla
    @Id

    // El id se generará automáticamente en MySQL
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El id del pedido no puede venir vacío
    @NotNull(message = "El id del pedido es obligatorio")

    // Se conecta con la columna pedido_id de la base de datos
    @Column(name = "pedido_id", nullable = false)
    private Long pedidoId;

    // La dirección de entrega no puede venir vacía
    @NotBlank(message = "La dirección de entrega es obligatoria")

    // La dirección no puede superar los 150 caracteres
    @Size(max = 150, message = "La dirección no puede superar los 150 caracteres")

    // Se conecta con la columna direccion_entrega
    @Column(name = "direccion_entrega", nullable = false, length = 150)
    private String direccionEntrega;

    // La empresa de transporte no puede venir vacía
    @NotBlank(message = "La empresa de transporte es obligatoria")

    // La empresa no puede superar los 100 caracteres
    @Size(max = 100, message = "La empresa no puede superar los 100 caracteres")

    // Se conecta con la columna empresa_transporte
    @Column(name = "empresa_transporte", nullable = false, length = 100)
    private String empresaTransporte;

    // El número de seguimiento no puede venir vacío
    @NotBlank(message = "El número de seguimiento es obligatorio")

    // El número de seguimiento no puede superar los 80 caracteres
    @Size(max = 80, message = "El número de seguimiento no puede superar los 80 caracteres")

    // El número de seguimiento será único en la base de datos
    @Column(name = "numero_seguimiento", nullable = false, unique = true, length = 80)
    private String numeroSeguimiento;

    // El estado del despacho no puede venir vacío
    @NotBlank(message = "El estado es obligatorio")

    // El estado no puede superar los 40 caracteres
    @Size(max = 40, message = "El estado no puede superar los 40 caracteres")

    // Se conecta con la columna estado
    @Column(nullable = false, length = 40)
    private String estado;

    // El estado del pago no puede venir vacío
    @NotBlank(message = "El estado del pago es obligatorio")

    // El estado del pago no puede superar los 40 caracteres
    @Size(max = 40, message = "El estado del pago no puede superar los 40 caracteres")

    // Se conecta con la columna estado_pago
    @Column(name = "estado_pago", nullable = false, length = 40)
    private String estadoPago;

    // La fecha estimada de entrega no puede venir vacía
    @NotNull(message = "La fecha estimada de entrega es obligatoria")

    // Se conecta con la columna fecha_estimada_entrega
    @Column(name = "fecha_estimada_entrega", nullable = false)
    private LocalDate fechaEstimadaEntrega;

    // Constructor vacío obligatorio para JPA
    public Despacho() {
    }

    // Constructor con todos los datos del despacho
    public Despacho(Long id, Long pedidoId, String direccionEntrega, String empresaTransporte,
                    String numeroSeguimiento, String estado, String estadoPago,
                    LocalDate fechaEstimadaEntrega) {
        this.id = id;
        this.pedidoId = pedidoId;
        this.direccionEntrega = direccionEntrega;
        this.empresaTransporte = empresaTransporte;
        this.numeroSeguimiento = numeroSeguimiento;
        this.estado = estado;
        this.estadoPago = estadoPago;
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }

    // Devuelve el id del despacho
    public Long getId() {
        return id;
    }

    // Asigna el id del despacho
    public void setId(Long id) {
        this.id = id;
    }

    // Devuelve el id del pedido
    public Long getPedidoId() {
        return pedidoId;
    }

    // Asigna el id del pedido
    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    // Devuelve la dirección de entrega
    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    // Asigna la dirección de entrega
    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    // Devuelve la empresa de transporte
    public String getEmpresaTransporte() {
        return empresaTransporte;
    }

    // Asigna la empresa de transporte
    public void setEmpresaTransporte(String empresaTransporte) {
        this.empresaTransporte = empresaTransporte;
    }

    // Devuelve el número de seguimiento
    public String getNumeroSeguimiento() {
        return numeroSeguimiento;
    }

    // Asigna el número de seguimiento
    public void setNumeroSeguimiento(String numeroSeguimiento) {
        this.numeroSeguimiento = numeroSeguimiento;
    }

    // Devuelve el estado del despacho
    public String getEstado() {
        return estado;
    }

    // Asigna el estado del despacho
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Devuelve el estado del pago
    public String getEstadoPago() {
        return estadoPago;
    }

    // Asigna el estado del pago
    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    // Devuelve la fecha estimada de entrega
    public LocalDate getFechaEstimadaEntrega() {
        return fechaEstimadaEntrega;
    }

    // Asigna la fecha estimada de entrega
    public void setFechaEstimadaEntrega(LocalDate fechaEstimadaEntrega) {
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }
}