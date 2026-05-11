package com.quickorder360.quickorder360.inventario.model;

// Importamos anotaciones de JPA para conectar esta clase con la tabla inventario
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

// Indica que esta clase será una entidad de base de datos
@Entity

// Indica que esta entidad usará la tabla llamada inventario
@Table(name = "inventario")
public class Inventario {

    // Este campo será la clave primaria de la tabla
    @Id

    // El id se generará automáticamente en MySQL
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El id del producto no puede venir vacío
    @NotNull(message = "El id del producto es obligatorio")

    // Se conecta con la columna producto_id y no permite productos repetidos
    @Column(name = "producto_id", nullable = false, unique = true)
    private Long productoId;

    // El nombre del producto no puede venir vacío
    @NotBlank(message = "El nombre del producto es obligatorio")

    // El nombre no puede superar los 100 caracteres
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")

    // Se conecta con la columna nombre_producto
    @Column(name = "nombre_producto", nullable = false, length = 100)
    private String nombreProducto;

    // El stock actual no puede venir vacío
    @NotNull(message = "El stock actual es obligatorio")

    // El stock actual no puede ser negativo
    @PositiveOrZero(message = "El stock actual no puede ser negativo")

    // Se conecta con la columna stock_actual
    @Column(name = "stock_actual", nullable = false)
    private Integer stockActual;

    // El stock mínimo no puede venir vacío
    @NotNull(message = "El stock mínimo es obligatorio")

    // El stock mínimo no puede ser negativo
    @PositiveOrZero(message = "El stock mínimo no puede ser negativo")

    // Se conecta con la columna stock_minimo
    @Column(name = "stock_minimo", nullable = false)
    private Integer stockMinimo;

    // La ubicación no puede venir vacía
    @NotBlank(message = "La ubicación es obligatoria")

    // La ubicación no puede superar los 100 caracteres
    @Size(max = 100, message = "La ubicación no puede superar los 100 caracteres")

    // Se conecta con la columna ubicacion
    @Column(nullable = false, length = 100)
    private String ubicacion;

    // El estado no puede venir vacío
    @NotBlank(message = "El estado es obligatorio")

    // El estado no puede superar los 40 caracteres
    @Size(max = 40, message = "El estado no puede superar los 40 caracteres")

    // Se conecta con la columna estado
    @Column(nullable = false, length = 40)
    private String estado;

    // Constructor vacío obligatorio para JPA
    public Inventario() {
    }

    // Constructor con todos los datos del inventario
    public Inventario(Long id, Long productoId, String nombreProducto, Integer stockActual,
                      Integer stockMinimo, String ubicacion, String estado) {
        this.id = id;
        this.productoId = productoId;
        this.nombreProducto = nombreProducto;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    // Devuelve el id del inventario
    public Long getId() {
        return id;
    }

    // Asigna el id del inventario
    public void setId(Long id) {
        this.id = id;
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

    // Devuelve el stock actual
    public Integer getStockActual() {
        return stockActual;
    }

    // Asigna el stock actual
    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    // Devuelve el stock mínimo
    public Integer getStockMinimo() {
        return stockMinimo;
    }

    // Asigna el stock mínimo
    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    // Devuelve la ubicación del producto
    public String getUbicacion() {
        return ubicacion;
    }

    // Asigna la ubicación del producto
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    // Devuelve el estado del inventario
    public String getEstado() {
        return estado;
    }

    // Asigna el estado del inventario
    public void setEstado(String estado) {
        this.estado = estado;
    }
}