# 🎓 CRUD Cursos Spring Boot + MongoDB

## 📋 Descripción
Aplicación web desarrollada con **Spring Boot 3.5.6** y **MongoDB** para la gestión de cursos académicos. Implementa operaciones CRUD completas con una interfaz web moderna usando Bootstrap 5.

## 🚀 Características
- ✅ **CRUD Completo**: Crear, Leer, Actualizar y Eliminar cursos
- 🗄️ **Base de Datos**: MongoDB con Spring Data
- 🎨 **Interfaz Moderna**: Bootstrap 5.3.3 responsive
- 🔧 **Arquitectura MVC**: Modelo-Vista-Controlador
- 📱 **Responsive**: Diseño adaptable a dispositivos móviles

## 🛠️ Tecnologías
- **Backend**: Spring Boot 3.5.6, Spring Data MongoDB
- **Frontend**: Thymeleaf, Bootstrap 5.3.3
- **Base de Datos**: MongoDB
- **Java**: JDK 21
- **Build Tool**: Maven

## 📦 Estructura del Proyecto
```
src/
├── main/
│   ├── java/com/tecsup/prj_crud_spring_boot/
│   │   ├── modelo/
│   │   │   ├── documents/Curso.java
│   │   │   └── daos/CursoRepository.java
│   │   ├── servicios/
│   │   │   ├── CursoService.java
│   │   │   └── CursoServiceImpl.java
│   │   ├── controladores/
│   │   │   └── CursoController.java
│   │   └── PrjCrudSpringBootApplication.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           ├── index.html
│           ├── listView.html
│           └── formView.html
```

## ⚙️ Configuración

### 1. Prerrequisitos
- Java 21+
- MongoDB 8.0+
- Maven 3.6+

### 2. Configuración de MongoDB
```bash
# Iniciar MongoDB
mongod --dbpath "C:\data\db"
```

### 3. Configuración de la Aplicación
```properties
# application.properties
spring.data.mongodb.uri=mongodb://localhost:27017/escuela
server.port=8087
```

## 🚀 Ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/perez-gerardo/crud-cursos-spring-mongodb.git
cd crud-cursos-spring-mongodb
```

### 2. Ejecutar la aplicación
```bash
# Con Maven Wrapper
./mvnw spring-boot:run

# O con Maven
mvn spring-boot:run
```

### 3. Acceder a la aplicación
- **URL**: http://localhost:8087
- **Puerto**: 8087

## 📱 Funcionalidades

### 🏠 Página Principal
- Dashboard con navegación
- Acceso rápido a gestión de cursos
- Diseño responsive

### 📚 Gestión de Cursos
- **Listar**: Ver todos los cursos registrados
- **Crear**: Agregar nuevos cursos
- **Editar**: Modificar información de cursos existentes
- **Eliminar**: Remover cursos del sistema

### 🎨 Interfaz de Usuario
- Tabla responsive con Bootstrap
- Formularios con validación
- Mensajes de confirmación
- Navegación intuitiva

## 🗄️ Modelo de Datos

### Curso
```java
@Document(collection = "cursos")
public class Curso {
    @Id
    private String id;
    private String nombre;
    private int creditos;
}
```

## 🔧 Endpoints

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/` | Página principal |
| GET | `/listar` | Listar cursos |
| GET | `/crear` | Formulario crear curso |
| GET | `/crear/{id}` | Formulario editar curso |
| POST | `/crear` | Guardar curso |
| GET | `/eliminar/{id}` | Eliminar curso |

## 📊 Base de Datos

### MongoDB Collections
- **cursos**: Almacena la información de los cursos

### Ejemplo de Documento
```json
{
  "_id": "ObjectId",
  "nombre": "Desarrollo Web",
  "creditos": 4
}
```

## 🎯 Laboratorio 9 - Desarrollo de Aplicaciones Web

Este proyecto fue desarrollado como parte del **Laboratorio 9** de la materia "Desarrollo de Aplicaciones Web" con Spring Boot y MongoDB.

### 📝 Conclusiones del Laboratorio
1. **MongoDB vs MySQL**: MongoDB usa documentos JSON en lugar de tablas relacionales
2. **Configuración Diferente**: Requiere dependencias y configuración específica para NoSQL
3. **Arquitectura Consistente**: La estructura MVC se mantiene igual
4. **Gestión Manual**: MongoDB necesita iniciarse manualmente
5. **Integración Exitosa**: Spring Data MongoDB simplifica las operaciones CRUD

## 👨‍💻 Autor
**Agustín** - Estudiante de Desarrollo de Aplicaciones Web

## 📄 Licencia
Este proyecto es parte de un laboratorio académico.

---
*Desarrollado con ❤️ usando Spring Boot y MongoDB*