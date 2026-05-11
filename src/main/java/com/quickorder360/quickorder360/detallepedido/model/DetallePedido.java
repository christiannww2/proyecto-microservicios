package com.quickorder360.quickorder360.detallepedido.model;

// Importamos BigDecimal para manejar precios de forma correcta
import java.math.BigDecimal;

// Importamos anotaciones de JPA para conectar esta clase con la tabla detalle_pedido
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Importamos validaciones para controlar los datos que llegan desde Postman
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Indica que esta clase será una entidad de base de datos
@Entity

// Indica que esta entidad usará la tabla detalle_pedido
@Table(name = "detalle_pedido")
public class DetallePedido {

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

    // El id del producto no puede venir vacío
    @NotNull(message = "El id del producto es obligatorio")

    // Se conecta con la columna producto_id de la base de datos
    @Column(name = "producto_id", nullable = false)
    private Long productoId;

    // El nombre del producto no puede venir vacío
    @NotBlank(message = "El nombre del producto es obligatorio")

    // El nombre del producto no puede superar los 100 caracteres
    @Size(max = 100, message = "El nombre del producto no puede superar los 100 caracteres")

    // Se conecta con la columna nombre_producto
    @Column(name = "nombre_producto", nullable = false, length = 100)
    private String nombreProducto;

    // La cantidad no puede venir vacía
    @NotNull(message = "La cantidad es obligatoria")

    // La cantidad debe ser mayor que cero
    @Positive(message = "La cantidad debe ser mayor que cero")

    // Se conecta con la columna cantidad
    @Column(nullable = false)
    private Integer cantidad;

    // El precio unitario no puede venir vacío
    @NotNull(message = "El precio unitario es obligatorio")

    // El precio unitario debe ser mayor que cero
    @Positive(message = "El precio unitario debe ser mayor que cero")

    // Se conecta con la columna precio_unitario
    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    // El subtotal no puede venir vacío
    @NotNull(message = "El subtotal es obligatorio")

    // El subtotal debe ser mayor que cero
    @Positive(message = "El subtotal debe ser mayor que cero")

    // Se conecta con la columna subtotal
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    // Constructor vacío obligatorio para JPA
    public DetallePedido() {
    }

    // Constructor con todos los datos del detalle pedido
    public DetallePedido(Long id, Long pedidoId, Long productoId, String nombreProducto,
                         Integer cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {
        this.id = id;
        this.pedidoId = pedidoId;
        this.productoId = productoId;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    // Devuelve el id del detalle pedido
    public Long getId() {
        return id;
    }

    // Asigna el id del detalle pedido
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

    // Devuelve el id del producto
    public Long getProductoId() {
        return productoId;
    }

    // Asigna el id del producto
    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    // Devuelve el nombre del producto
    public String getNombreProducto() {
        return nombreProducto;
    }

    // Asigna el nombre del producto
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    // Devuelve la cantidad comprada
    public Integer getCantidad() {
        return cantidad;
    }

    // Asigna la cantidad comprada
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    // Devuelve el precio unitario
    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    // Asigna el precio unitario
    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    // Devuelve el subtotal
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    // Asigna el subtotal
    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}