Sistema de Gestión de Inventario - Tiendita de Don Pepe (tiendita-don-pepe-A3)

Aplicación web empresarial desarrollada con Java y Spring Boot bajo el patrón Modelo-Vista-Controlador (MVC), diseñada para digitalizar y controlar el inventario, registro de productos, ventas y movimientos de almacén de un negocio minorista.

Arquitectura y Estructura del Proyecto

El sistema organiza sus componentes en capas desacopladas para facilitar el mantenimiento y la escalabilidad:
• Entidades (entity): Mapeo Objeto-Relacional (JPA / Hibernate) de las tablas principales del negocio: productos, clientes, usuarios, ventas, detalle de ventas y movimientos de inventario.
• Repositorios (repository): Interfaces basadas en Spring Data JPA para el acceso eficiente y seguro a la base de datos relacional.
• Servicios (service): Capa de lógica de negocio donde se aplican las reglas de validación de stock, cálculos de transacciones y control de límites operativos de inventario.
• Controladores (controller): Gestión de rutas HTTP, recepción de formularios y comunicación entre la capa de servicios y las vistas.
• Vistas (templates / static): Interfaz web dinámica renderizada con Thymeleaf, HTML5, CSS3 y Bootstrap.

Funcionalidades Principales

• Control de Inventario en Tiempo Real: Registro de entradas, salidas y actualización automática de existencias por cada venta o movimiento registrado.
• Gestión de Ventas y Detalles: Creación de comprobantes de venta vinculados a clientes y usuarios, descontando el stock disponible con validaciones de negocio.
• Trazabilidad de Movimientos: Historial detallado de operaciones de almacén con registro del usuario responsable.
• Persistencia Relacional: Integración con MySQL mediante Spring Data JPA y configuración centralizada en application.properties.

Tecnologías Utilizadas

• Backend: Java, Spring Boot, Spring Web, Spring Data JPA (Hibernate)
• Frontend: Thymeleaf, HTML5, CSS3, Bootstrap
• Base de Datos: MySQL
• Gestor de Dependencias: Apache Maven

Cómo ejecutar el proyecto en local

1. Clonar el repositorio:
Ejecuta git clone https://github.com/carlosmato27/tiendita-don-pepe-A3.git en tu terminal.
2. Configurar la base de datos:
Crea una base de datos en MySQL y verifica las credenciales (spring.datasource.url, username y password) dentro del archivo src/main/resources/application.properties.
3. Compilar y ejecutar:
Abre el proyecto en tu IDE (NetBeans, IntelliJ IDEA o VS Code) o ejecuta ./mvnw spring-boot:run desde la raíz del proyecto, y abre http://localhost:8080 en tu navegador.
