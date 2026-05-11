# PROYECTO QuickOrder360

## Integrantes
- Cristian Morales
- Cesar Garcia

## Asignatura
FullStack 1 

## Descripción del proyecto
QuickOrder360 es una aplicación desarrollada con Spring Boot para la gestión de pedidos y procesos relacionados. El sistema permite administrar clientes, productos, inventario, pedidos, detalle de pedidos, pagos, despachos, notificaciones, reclamos y usuarios.

El proyecto utiliza una estructura organizada por módulos, aplicando el patrón Controller, Service, Repository y Model para separar responsabilidades dentro del código.

## Módulos implementados
1. Clientes
2. Despachos
3. Detalle Pedido
4. Inventario
5. Notificaciones
6. Pagos
7. Pedidos
8. Productos
9. Reclamos
10. Usuarios

## dependencias usadas para este microservicio
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- GitHub
- Visual Studio Code

## Estructura del proyecto
El proyecto está organizado usando el patrón CSR:

- Controller: recibe las solicitudes REST.
- Service: contiene la lógica del sistema.
- Repository: permite la comunicación con la base de datos.
- Model: representa las entidades del sistema.

## Base de datos
El sistema utiliza MySQL como base de datos.  
La conexión se configura en el archivo `application.properties`.

## Funcionalidades principales
- Crear registros.
- Listar registros.
- Buscar registros por ID.
- Actualizar registros.
- Eliminar registros.
- Persistir información en MySQL.
- Probar endpoints REST desde Postman.

## Cómo ejecutar el proyecto

1. Clonar el repositorio desde GitHub.
2. Abrir el proyecto en Visual Studio Code.
3. Crear la base de datos en MySQL.
4. Revisar la configuración del archivo `application.properties`.
5. Ejecutar la aplicación Spring Boot.
6. Probar los endpoints desde Postman.

## Pruebas realizadas
El proyecto fue probado con Postman usando los métodos:

- GET
- POST
- PUT
- DELETE

También se verificó la creación de tablas y registros en MySQL.