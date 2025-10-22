# Laboratorio CRUD Spring Boot

## Descripción
Este proyecto implementa un sistema CRUD (Create, Read, Update, Delete) para la gestión de cursos y alumnos utilizando Spring Boot, MySQL y Thymeleaf.

## Requisitos Previos
- Java 21 o superior
- Maven 3.6+
- WAMP Server (con MySQL)
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Configuración de la Base de Datos

### 1. Configurar WAMP Server
1. Inicia WAMP Server
2. Asegúrate de que MySQL esté ejecutándose
3. Accede a phpMyAdmin (http://localhost/phpmyadmin)
4. Crea una nueva base de datos llamada `escuela`

### 2. Configuración de la Aplicación
El archivo `application.properties` ya está configurado para conectarse a:
- **URL**: `jdbc:mysql://localhost:3306/escuela?createDatabaseIfNotExist=true`
- **Usuario**: `root`
- **Contraseña**: (vacía)
- **Puerto**: `8080`

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/tecsup/prj_crud_spring_boot/
│   │       ├── PrjCrudSpringBootApplication.java
│   │       ├── controladores/
│   │       │   ├── CursoController.java
│   │       │   └── AlumnoController.java
│   │       ├── modelo/
│   │       │   ├── daos/
│   │       │   │   ├── CursoRepository.java
│   │       │   │   └── AlumnoRepository.java
│   │       │   └── entidades/
│   │       │       ├── Curso.java
│   │       │       └── Alumno.java
│   │       └── servicios/
│   │           ├── CursoService.java
│   │           ├── CursoServiceImpl.java
│   │           ├── AlumnoService.java
│   │           └── AlumnoServiceImpl.java
│   └── resources/
│       ├── application.properties
│       ├── import.sql
│       └── templates/
│           ├── index.html
│           ├── listView.html
│           ├── formView.html
│           └── alumno/
│               ├── listView.html
│               └── formView.html
```

## Funcionalidades Implementadas

### Módulo de Cursos
- **ID**: Clave primaria auto-incremental
- **Nombre**: Campo obligatorio (máximo 30 caracteres)
- **Créditos**: Campo numérico

### Módulo de Alumnos
- **ID**: Clave primaria auto-incremental
- **Nombres**: Campo obligatorio (máximo 50 caracteres)
- **Apellidos**: Campo obligatorio (máximo 50 caracteres)
- **Código**: Campo obligatorio único (8 caracteres)
- **Email**: Campo opcional con validación de email
- **Teléfono**: Campo opcional
- **Estado**: Campo opcional (Activo, Inactivo, Suspendido, Egresado)

### Operaciones CRUD Disponibles
1. **Crear**: Formularios para agregar nuevos registros
2. **Leer**: Listas con todos los registros disponibles
3. **Actualizar**: Editar información de registros existentes
4. **Eliminar**: Eliminar registros con confirmación

### Páginas Web
- **Inicio** (`/`): Página principal con navegación
- **Lista de Cursos** (`/listar`): Tabla con todos los cursos
- **Formulario de Curso** (`/crear`): Para crear/editar cursos
- **Lista de Alumnos** (`/alumnos`): Tabla con todos los alumnos
- **Formulario de Alumno** (`/alumnos/crear`): Para crear/editar alumnos

## Cómo Ejecutar

### 1. Preparar la Base de Datos
```bash
# Asegúrate de que WAMP Server esté ejecutándose
# La aplicación creará automáticamente la base de datos 'escuela'
```

### 2. Compilar y Ejecutar
```bash
# En la raíz del proyecto
.\mvnw.cmd spring-boot:run
```

### 3. Acceder a la Aplicación
- Abre tu navegador
- Ve a: `http://localhost:8080`
- La aplicación creará automáticamente las tablas e insertará datos iniciales

## Datos Iniciales

### Cursos
- Programmer (5 créditos)
- Developer (5 créditos)
- Expert (5 créditos)

### Alumnos
- Juan Carlos Pérez García (20240001) - Activo
- María Elena Rodríguez López (20240002) - Activo
- Carlos Alberto González Silva (20240003) - Inactivo
- Ana Patricia Martínez Torres (20240004) - Activo
- Luis Fernando Hernández Cruz (20240005) - Suspendido

## Tecnologías Utilizadas
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **Spring MVC**
- **Thymeleaf**
- **MySQL**
- **Bootstrap 5.3.3**
- **Maven**

## Endpoints Disponibles

### Cursos
- `GET /` - Página de inicio
- `GET /listar` - Lista de cursos
- `GET /crear` - Formulario para crear curso
- `GET /crear/{id}` - Formulario para editar curso
- `POST /crear` - Guardar/actualizar curso
- `GET /eliminar/{id}` - Eliminar curso

### Alumnos
- `GET /alumnos` - Lista de alumnos
- `GET /alumnos/crear` - Formulario para crear alumno
- `GET /alumnos/crear/{id}` - Formulario para editar alumno
- `POST /alumnos/crear` - Guardar/actualizar alumno
- `GET /alumnos/eliminar/{id}` - Eliminar alumno

## Características Destacadas
- **Interfaz Responsiva**: Diseño Bootstrap adaptativo
- **Navegación Intuitiva**: Menús desplegables organizados
- **Validaciones**: Campos obligatorios y formatos específicos
- **Mensajes de Retroalimentación**: Confirmaciones de éxito y error
- **Estados Visuales**: Badges de colores para estados de alumnos
- **Confirmaciones**: Diálogos de confirmación para eliminaciones

¡Tu laboratorio está completo y listo para ejecutarse!
