# Servicio de Gestión de Usuarios

Servicio RESTful construido con Spring Boot 3 que permite gestionar usuarios, roles y la asignación de roles a usuarios.

## Características

- Gestión de roles: crear y listar
- Gestión de usuarios: crear y listar
- Asignación de roles a usuarios con notificaciones (patrón Observer para auditoría y correo)
- Validación de datos con Jakarta Validation
- Base de datos H2 en memoria
- Seguridad abierta (todas las rutas permitidas) para facilitar pruebas

## Requisitos

- Java 17 o superior
- Gradle 7.6 o superior

## Configuración

1. Clonar el repositorio
2. Configurar las propiedades de la base de datos en `src/main/resources/application.properties`
3. Ejecutar la aplicación
   - Linux/Mac: `./gradlew bootRun`
   - Windows: `gradlew.bat bootRun`

## API Endpoints

Las respuestas están envueltas en `BaseResponse<T>`:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": { }
}
```

### Roles (`/api/role`)

- `GET /api/role` — Listar todos los roles
- `POST /api/role` — Crear un nuevo rol

Request ejemplo (POST /api/role):
```json
{
  "nombre": "Administrador",
  "codigo": "ADMIN",
  "estado": true
}
```

### Usuarios (`/api/user`)

- `GET /api/user` — Listar todos los usuarios
- `POST /api/user` — Crear un nuevo usuario

Request ejemplo (POST /api/user):
```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "numeroDocumento": "1723456789",
  "login": "j.perez",
  "clave": "Secr3ta!",
  "estado": true
}
```

### Asignación de Roles a Usuarios (`/api/userRole`)

- `POST /api/userRole` — Asignar un rol a un usuario. Devuelve una lista de notificaciones generadas por los observadores (auditoría y correo).

Request ejemplo (POST /api/userRole):
```json
{
  "idUsuario": 1,
  "idRol": 2,
  "estado": true
}
```

Respuesta ejemplo:
```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": [
    { "service": "AuditService", "message": "Asignación registrada" },
    { "service": "EmailService", "message": "Correo enviado" }
  ]
}
```

## Base de Datos H2

La aplicación utiliza una base de datos H2 en memoria. Puedes acceder a la consola H2 en:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:gestion_usuario_db`
- Username: `sa`
- Password: (vacío)

Configuración relevante (`src/main/resources/application.properties`):
```
spring.datasource.url=jdbc:h2:mem:gestion_usuario_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## Seguridad

Configuración abierta para facilitar pruebas locales (`SecurityConfig`):
- CSRF deshabilitado
- Todas las solicitudes permitidas (`permitAll`)

## Estructura del Proyecto

```
src/main/java/com/chapter/
├── configuration/        # Configuraciones de seguridad y otras
├── controller/           # Controladores REST
├── dto/                  # Objetos de Transferencia de Datos
├── entity/               # Entidades de la base de datos
├── exception/            # Manejo de excepciones
├── mapper/               # Mapeadores entre entidades y DTOs
├── repository/           # Repositorios de datos
└── service/              # Lógica de negocio
```

## Ejecutando las Pruebas

Para ejecutar las pruebas, usa el siguiente comando:

```bash
./gradlew test
```

## Construcción

Para construir el proyecto:

```bash
./gradlew build
```

## Despliegue

El archivo JAR se puede encontrar en `build/libs/` después de la construcción.

## Notas adicionales

- Los DTOs se validan con Jakarta Validation (anotaciones como `@NotBlank`, `@Size`, `@NotNull`).
- Las respuestas siguen el contrato `BaseResponse<T>` para uniformidad.
- El manejo global de errores está centralizado en `exception/GlobalExceptionHandler.java`.
