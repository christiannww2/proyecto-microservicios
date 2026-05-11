package com.quickorder360.quickorder360.clientes.model;

// Importamos anotaciones de JPA para conectar esta clase con una tabla de MySQL
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Esta anotación indica que la clase será una entidad de base de datos
@Entity

// Esta anotación indica que la entidad usará la tabla llamada "clientes"
@Table(name = "clientes")
public class Cliente {

    // Este campo será la clave primaria de la tabla
    @Id

    // El id se generará automáticamente en MySQL
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El nombre no puede venir vacío
    @NotBlank(message = "El nombre es obligatorio")

    // El nombre no puede superar los 80 caracteres
    @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")

    // Configura la columna nombre en la base de datos
    @Column(nullable = false, length = 80)
    private String nombre;

    // El apellido no puede venir vacío
    @NotBlank(message = "El apellido es obligatorio")

    // El apellido no puede superar los 80 caracteres
    @Size(max = 80, message = "El apellido no puede superar los 80 caracteres")

    // Configura la columna apellido en la base de datos
    @Column(nullable = false, length = 80)
    private String apellido;

    // El correo no puede venir vacío
    @NotBlank(message = "El correo es obligatorio")

    // Valida que el correo tenga formato correcto
    @Email(message = "El correo debe tener un formato válido")

    // El correo no puede superar los 120 caracteres
    @Size(max = 120, message = "El correo no puede superar los 120 caracteres")

    // Configura la columna correo como obligatoria y única
    @Column(nullable = false, unique = true, length = 120)
    private String correo;

    // El teléfono no puede venir vacío
    @NotBlank(message = "El teléfono es obligatorio")

    // El teléfono no puede superar los 20 caracteres
    @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres")

    // Configura la columna telefono en la base de datos
    @Column(nullable = false, length = 20)
    private String telefono;

    // La dirección no puede venir vacía
    @NotBlank(message = "La dirección es obligatoria")

    // La dirección no puede superar los 150 caracteres
    @Size(max = 150, message = "La dirección no puede superar los 150 caracteres")

    // Configura la columna direccion en la base de datos
    @Column(nullable = false, length = 150)
    private String direccion;

    // Constructor vacío obligatorio para que JPA pueda crear objetos Cliente
    public Cliente() {
    }

    // Constructor con todos los datos del cliente
    public Cliente(Long id, String nombre, String apellido, String correo, String telefono, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Devuelve el id del cliente
    public Long getId() {
        return id;
    }

    // Asigna el id del cliente
    public void setId(Long id) {
        this.id = id;
    }

    // Devuelve el nombre del cliente
    public String getNombre() {
        return nombre;
    }

    // Asigna el nombre del cliente
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve el apellido del cliente
    public String getApellido() {
        return apellido;
    }

    // Asigna el apellido del cliente
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Devuelve el correo del cliente
    public String getCorreo() {
        return correo;
    }

    // Asigna el correo del cliente
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Devuelve el teléfono del cliente
    public String getTelefono() {
        return telefono;
    }

    // Asigna el teléfono del cliente
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Devuelve la dirección del cliente
    public String getDireccion() {
        return direccion;
    }

    // Asigna la dirección del cliente
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}