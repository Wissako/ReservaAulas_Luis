# 🏫 API REST de Reservas de Aulas

Sistema de gestión de reservas de aulas para centros educativos desarrollado con Spring Boot.

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Modelo de Datos](#modelo-de-datos)
- [Endpoints API](#endpoints-api)
- [DTOs](#dtos)
- [Autenticación y Autorización](#autenticación-y-autorización)
- [Validaciones de Negocio](#validaciones-de-negocio)
- [Manejo de Errores](#manejo-de-errores)
- [Pruebas](#pruebas)

## 📝 Descripción

API REST para gestionar las reservas de aulas comunes de un centro educativo, permitiendo:
- Gestión de aulas (crear, modificar, eliminar, listar)
- Gestión de reservas con validaciones de negocio
- Gestión de horarios
- Autenticación y autorización con JWT
- Control de acceso basado en roles (ADMIN, PROFESOR)

## 🛠 Tecnologías

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **Spring Security**
- **JWT (JSON Web Tokens)**
- **MySQL**
- **Lombok**
- **Maven**

## 📦 Requisitos Previos

- Java 21 o superior
- Maven 3.6+
- MySQL 8.0+
- Postman (para pruebas)

## 🚀 Instalación

1. **Clonar el repositorio**
```bash
git clone <url-del-repositorio>
cd ReservaAulas_Luis
```

2. **Crear la base de datos**
```sql
CREATE DATABASE reserva CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **Configurar application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/reserva
spring.datasource.username=root
spring.datasource.password=1234
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

4. **Compilar y ejecutar**
```bash
./mvnw clean install
./mvnw spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## ⚙️ Configuración

### Variables de Entorno
Puedes configurar las siguientes variables:

- `SPRING_DATASOURCE_URL`: URL de la base de datos
- `SPRING_DATASOURCE_USERNAME`: Usuario de MySQL
- `SPRING_DATASOURCE_PASSWORD`: Contraseña de MySQL

## 📊 Modelo de Datos

### Entidades

#### Aula
```java
{
  "id": Long,
  "nombre": String,
  "capacidad": Integer,
  "esAulaDeOrdenadores": Boolean,
  "numeroOrdenadores": Integer,
  "reservas": List<Reserva>
}
```

#### Reserva
```java
{
  "id": Long,
  "fecha": LocalDateTime,
  "motivo": String,
  "numAsistentes": Integer,
  "fechaCreacion": LocalDate,
  "aula": Aula,
  "horarios": List<Horario>,
  "usuario": Usuario
}
```

#### Horario
```java
{
  "id": Long,
  "diaSemana": Enum (LUNES, MARTES, MIERCOLES, JUEVES, VIERNES),
  "sesionDia": Integer,
  "horaInicio": LocalTime,
  "horaFin": LocalTime,
  "reservas": List<Reserva>
}
```

#### Usuario
```java
{
  "id": Long,
  "nombre": String,
  "email": String,
  "password": String (encriptada),
  "roles": String (ROLE_ADMIN, ROLE_PROFESOR),
  "reservas": List<Reserva>
}
```

## 🔌 Endpoints API

### 🔐 Autenticación

#### Registro
```http
POST /auth/register
Content-Type: application/json

{
  "nombre": "Juan Pérez",
  "email": "juan@ejemplo.com",
  "password": "password123"
}
```
**Rol requerido:** Público

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "juan@ejemplo.com",
  "password": "password123"
}
```
**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
**Rol requerido:** Público

#### Obtener Perfil
```http
GET /auth/perfil
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

### 👤 Usuarios

#### Modificar Usuario
```http
PUT /auth/usuario/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Juan Pérez Actualizado",
  "email": "juan.nuevo@ejemplo.com"
}
```
**Rol requerido:** ROLE_ADMIN o el propio usuario

#### Cambiar Contraseña
```http
PATCH /auth/usuario/cambiar-pass
Authorization: Bearer {token}
Content-Type: application/json

{
  "passwordActual": "password123",
  "nuevaPassword": "nuevoPassword456"
}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Eliminar Usuario
```http
DELETE /auth/usuario/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_ADMIN

### 🏢 Aulas

#### Listar Todas las Aulas
```http
GET /aulas
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Filtrar Aulas por Capacidad
```http
GET /aulas?capacidad=30
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Filtrar Aulas con Ordenadores
```http
GET /aulas?ordenadores=true
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Obtener Aula por ID
```http
GET /aulas/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Crear Aula
```http
POST /aulas
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Aula 101",
  "capacidad": 30,
  "esAulaDeOrdenadores": true,
  "numeroOrdenadores": 25
}
```
**Rol requerido:** ROLE_ADMIN

#### Modificar Aula
```http
PUT /aulas/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Aula 101 Actualizada",
  "capacidad": 35,
  "esAulaDeOrdenadores": true,
  "numeroOrdenadores": 30
}
```
**Rol requerido:** ROLE_ADMIN

#### Eliminar Aula
```http
DELETE /aulas/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_ADMIN

#### Ver Reservas de un Aula
```http
GET /aulas/{id}/reservas
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Ver Reservas Futuras de un Aula
```http
GET /aulas/{id}/reservas-futuras
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

### 📅 Reservas

#### Listar Todas las Reservas
```http
GET /reservas
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Obtener Reserva por ID
```http
GET /reservas/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Crear Reserva
```http
POST /reservas
Authorization: Bearer {token}
Content-Type: application/json

{
  "fecha": "2025-01-20T10:00:00",
  "motivo": "Clase de programación",
  "numAsistentes": 25,
  "aula": {
    "id": 1
  },
  "horarios": [
    {"id": 1},
    {"id": 2}
  ]
}
```
**Validaciones:**
- No permitir fechas pasadas
- No solapar reservas
- Asistentes ≤ capacidad del aula

**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Modificar Reserva
```http
PUT /reservas/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "fecha": "2025-01-21T10:00:00",
  "motivo": "Clase de programación - Actualizada",
  "numAsistentes": 28,
  "aula": {
    "id": 1
  },
  "horarios": [
    {"id": 1},
    {"id": 2}
  ]
}
```
**Rol requerido:** ROLE_ADMIN o el usuario que creó la reserva

#### Eliminar Reserva
```http
DELETE /reservas/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_ADMIN o el usuario que creó la reserva

### ⏰ Horarios

#### Listar Todos los Horarios
```http
GET /horarios
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Obtener Horario por ID
```http
GET /horarios/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Crear Horario
```http
POST /horarios
Authorization: Bearer {token}
Content-Type: application/json

{
  "diaSemana": "LUNES",
  "sesionDia": 1,
  "horaInicio": "08:00:00",
  "horaFin": "09:00:00"
}
```
**Rol requerido:** ROLE_ADMIN

#### Modificar Horario
```http
PUT /horarios/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "diaSemana": "LUNES",
  "sesionDia": 1,
  "horaInicio": "08:30:00",
  "horaFin": "09:30:00"
}
```
**Rol requerido:** ROLE_ADMIN

#### Eliminar Horario
```http
DELETE /horarios/{id}
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_ADMIN

#### Filtrar por Día de la Semana
```http
GET /horarios/dia/LUNES
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

#### Filtrar por Sesión
```http
GET /horarios/sesion/1
Authorization: Bearer {token}
```
**Rol requerido:** ROLE_PROFESOR, ROLE_ADMIN

## 📦 DTOs

### AulaRequest
```java
{
  "nombre": String (obligatorio),
  "capacidad": Integer (obligatorio, min=1),
  "esAulaDeOrdenadores": Boolean (obligatorio),
  "numeroOrdenadores": Integer (opcional, min=0)
}
```

### AulaDTO
```java
{
  "id": Long,
  "nombre": String,
  "capacidad": Integer,
  "esAulaDeOrdenadores": Boolean,
  "numeroOrdenadores": Integer
}
```

### ReservaRequest
```java
{
  "fecha": LocalDateTime (obligatorio, futura),
  "motivo": String (obligatorio),
  "numAsistentes": Integer (obligatorio, min=1),
  "aulaId": Long (obligatorio),
  "horariosIds": List<Long> (opcional)
}
```

### ReservaDTO
```java
{
  "id": Long,
  "fecha": LocalDateTime,
  "motivo": String,
  "numAsistentes": Integer,
  "fechaCreacion": LocalDate,
  "aula": AulaDTO,
  "horarios": List<HorarioDTO>,
  "usuarioEmail": String
}
```

### HorarioRequest
```java
{
  "diaSemana": DiaSemana (obligatorio),
  "sesionDia": Integer (obligatorio, min=1),
  "horaInicio": LocalTime (obligatorio),
  "horaFin": LocalTime (obligatorio)
}
```

### HorarioDTO
```java
{
  "id": Long,
  "diaSemana": DiaSemana,
  "sesionDia": Integer,
  "horaInicio": LocalTime,
  "horaFin": LocalTime
}
```

### LoginRequest
```java
{
  "email": String (obligatorio, formato email),
  "password": String (obligatorio)
}
```

### RegisterRequest
```java
{
  "email": String (obligatorio, formato email),
  "password": String (obligatorio, min=6),
  "nombre": String (opcional)
}
```

### UsuarioUpdateRequest
```java
{
  "nombre": String (opcional),
  "email": String (opcional, formato email)
}
```

### CambiarPasswordRequest
```java
{
  "passwordActual": String (obligatorio),
  "nuevaPassword": String (obligatorio, min=6)
}
```

## 🔐 Autenticación y Autorización

### Sistema de Autenticación
- Se utiliza **JWT (JSON Web Tokens)** para la autenticación
- Los tokens tienen una validez de **24 horas**
- Todos los endpoints (excepto `/auth/login` y `/auth/register`) requieren autenticación

### Uso del Token
Incluir el token en el header de cada petición:
```http
Authorization: Bearer {tu_token_aquí}
```

### Roles y Permisos

#### ROLE_ADMIN
**Acceso completo a:**
- ✅ Crear, modificar y eliminar aulas
- ✅ Crear, modificar y eliminar horarios
- ✅ Ver todas las reservas
- ✅ Eliminar cualquier reserva
- ✅ Modificar y eliminar usuarios
- ✅ Ver reservas de aulas

#### ROLE_PROFESOR
**Acceso a:**
- ✅ Ver aulas
- ✅ Ver horarios
- ✅ Crear reservas
- ✅ Ver todas las reservas
- ✅ Eliminar solo sus propias reservas
- ✅ Modificar solo sus propias reservas
- ✅ Ver reservas de aulas
- ❌ Crear, modificar o eliminar aulas
- ❌ Crear, modificar o eliminar horarios
- ❌ Eliminar reservas de otros usuarios

## ✅ Validaciones de Negocio

### Reservas
1. **No permitir reservas en el pasado**
   - La fecha de la reserva debe ser futura

2. **No permitir solapamiento**
   - No puede haber dos reservas para la misma aula, en la misma fecha y con horarios que se solapen

3. **Capacidad del aula**
   - El número de asistentes no puede superar la capacidad del aula

### Aulas
1. **Aulas de ordenadores**
   - Si `esAulaDeOrdenadores = true`, debe tener al menos 1 ordenador
   - Si `esAulaDeOrdenadores = false`, `numeroOrdenadores` debe ser null

2. **Capacidad**
   - La capacidad debe ser mayor a 0

### Usuarios
1. **Email único**
   - No pueden existir dos usuarios con el mismo email

2. **Contraseña**
   - Mínimo 6 caracteres
   - Se almacena encriptada con BCrypt

## ❌ Manejo de Errores

### Estructura de Respuesta de Error
```json
{
  "timestamp": "2025-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "mensaje": "Descripción del error"
}
```

### Errores de Validación
```json
{
  "timestamp": "2025-01-15T10:30:00",
  "status": 400,
  "error": "Error de validación",
  "mensaje": "Los datos enviados no son válidos",
  "errores": {
    "email": "El email debe ser válido",
    "password": "La contraseña debe tener al menos 6 caracteres"
  }
}
```

### Códigos de Estado HTTP

- `200 OK`: Operación exitosa
- `201 Created`: Recurso creado exitosamente
- `204 No Content`: Recurso eliminado exitosamente
- `400 Bad Request`: Datos inválidos o error de validación
- `401 Unauthorized`: No autenticado o token inválido
- `403 Forbidden`: No tiene permisos para esta operación
- `404 Not Found`: Recurso no encontrado
- `500 Internal Server Error`: Error del servidor

## 🧪 Pruebas

### Con Postman

1. **Importar Collection**
   - Crear una colección en Postman
   - Configurar variable de entorno `baseUrl` = `http://localhost:8080`
   - Configurar variable de entorno `token` para almacenar el JWT

2. **Flujo de Prueba Básico**

   a. **Registrar usuario**
   ```
   POST {{baseUrl}}/auth/register
   ```

   b. **Login y obtener token**
   ```
   POST {{baseUrl}}/auth/login
   ```
   Guardar el token en la variable `token`

   c. **Crear aulas**
   ```
   POST {{baseUrl}}/aulas
   Authorization: Bearer {{token}}
   ```

   d. **Crear horarios**
   ```
   POST {{baseUrl}}/horarios
   Authorization: Bearer {{token}}
   ```

   e. **Crear reservas**
   ```
   POST {{baseUrl}}/reservas
   Authorization: Bearer {{token}}
   ```

### Ejemplos de Datos de Prueba

#### Aulas
```json
[
  {
    "nombre": "Aula 101",
    "capacidad": 30,
    "esAulaDeOrdenadores": true,
    "numeroOrdenadores": 25
  },
  {
    "nombre": "Aula 202",
    "capacidad": 40,
    "esAulaDeOrdenadores": false,
    "numeroOrdenadores": null
  }
]
```

#### Horarios
```json
[
  {
    "diaSemana": "LUNES",
    "sesionDia": 1,
    "horaInicio": "08:00:00",
    "horaFin": "09:00:00"
  },
  {
    "diaSemana": "LUNES",
    "sesionDia": 2,
    "horaInicio": "09:00:00",
    "horaFin": "10:00:00"
  }
]
```

## 📁 Estructura del Proyecto

```
ReservaAulas_Luis/
├── src/
│   ├── main/
│   │   ├── java/com/Luis/ReservaAulas_Luis/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controllers/
│   │   │   │   ├── AulaController.java
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── HorarioController.java
│   │   │   │   ├── ReservaController.java
│   │   │   │   └── UsuarioController.java
│   │   │   ├── DTO/
│   │   │   │   ├── AulaDTO.java
│   │   │   │   ├── AulaRequest.java
│   │   │   │   ├── ReservaDTO.java
│   │   │   │   ├── ReservaRequest.java
│   │   │   │   ├── HorarioDTO.java
│   │   │   │   ├── HorarioRequest.java
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── UsuarioDTO.java
│   │   │   │   ├── UsuarioUpdateRequest.java
│   │   │   │   └── CambiarPasswordRequest.java
│   │   │   ├── entities/
│   │   │   │   ├── Aula.java
│   │   │   │   ├── Horario.java
│   │   │   │   ├── Reserva.java
│   │   │   │   └── Usuario.java
│   │   │   ├── exception/
│   │   │   │   ├── AulaException.java
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ReservaException.java
│   │   │   ├── repository/
│   │   │   │   ├── AulaRepository.java
│   │   │   │   ├── HorarioRepository.java
│   │   │   │   ├── ReservaRepository.java
│   │   │   │   └── UsuarioRepository.java
│   │   │   ├── service/
│   │   │   │   ├── AulaService.java
│   │   │   │   ├── CustomUserDetailsService.java
│   │   │   │   ├── JwtService.java
│   │   │   │   └── ReservaService.java
│   │   │   └── ReservaAulasLuisApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🚀 Despliegue

### Opciones de Despliegue Gratuitas

#### 1. Railway (Backend)
```bash
# Instalar Railway CLI
npm i -g @railway/cli

# Login
railway login

# Deploy
railway up
```

#### 2. Render (Backend)
- Crear cuenta en render.com
- Conectar repositorio de GitHub
- Configurar variables de entorno
- Deploy automático

#### 3. Vercel/Netlify (Frontend HTML)
- Subir el archivo `reserva_aulas_ui.html`
- Configurar la variable API_URL con la URL del backend

### Variables de Entorno para Producción
```properties
SPRING_DATASOURCE_URL=jdbc:mysql://<host>:<port>/reserva
SPRING_DATASOURCE_USERNAME=<usuario>
SPRING_DATASOURCE_PASSWORD=<password>
SPRING_JPA_HIBERNATE_DDL_AUTO=update
```

## 📞 Contacto y Soporte

- **Desarrollador:** Luis
- **Email:** [tu-email@ejemplo.com]
- **GitHub:** [tu-usuario-github]

## 📄 Licencia

Este proyecto es parte de un trabajo académico para el curso de Desarrollo Web.

---

**Última actualización:** Enero 2025