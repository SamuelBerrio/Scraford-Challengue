# Credilya Todo Service

Proyecto de gestión de tareas (To-Do) implementado siguiendo los principios de Clean Architecture y Domain-Driven Design (DDD), desarrollado como parte del reto de entrenamiento con el Scaffold de Bancolombia.

## Descripción del Proyecto

Este microservicio proporciona una API REST completa para la gestión de tareas, implementando operaciones CRUD (Create, Read, Update, Delete) con una arquitectura hexagonal estricta. El proyecto demuestra la aplicación práctica de patrones de diseño modernos y mejores prácticas de desarrollo de software.

### Funcionalidades Principales

- Crear nuevas tareas
- Consultar todas las tareas o buscar una específica por ID
- Actualizar tareas existentes
- Eliminar tareas
- Filtrar tareas por estado (PENDING, IN_PROGRESS, COMPLETED)

## Arquitectura del Proyecto

El proyecto está estructurado siguiendo los principios de Clean Architecture, separando claramente las responsabilidades en capas independientes y desacopladas.

### Domain Layer (Capa de Dominio)

Esta capa contiene la lógica de negocio pura, completamente independiente de frameworks y tecnologías externas. Define el modelo de dominio, las reglas de negocio y los contratos de acceso a datos.

```
domain/
├── model/          ← Aquí está definido qué es un TODO
│   └── todo/
│       ├── Todo.java                    (La tarea en sí)
│       ├── TodoStatus.java              (PENDING, IN_PROGRESS, COMPLETED)
│       ├── commands/                    (Órdenes que le das al sistema)
│       │   ├── CreateTodoCommand.java
│       │   ├── UpdateTodoCommand.java
│       │   └── DeleteTodoCommand.java
│       ├── queries/                     (Preguntas que le haces al sistema)
│       │   ├── GetTodoByIdQuery.java
│       │   └── ListTodosQuery.java
│       ├── results/                     (Respuestas del sistema)
│       │   └── TodoDeletedResult.java
│       ├── exceptions/                  (Errores personalizados)
│       │   ├── TodoNotFoundException.java
│       │   └── TodoAlreadyExistsException.java
│       ├── constants/                   (Números y textos fijos)
│       │   ├── TodoConstants.java
│       │   ├── ExceptionMessages.java
│       │   ├── ValidationMessages.java
│       │   └── LogMessages.java
│       └── gateways/                    (Contratos con la base de datos)
│           └── TodoRepository.java
│
└── usecase/        ← Los casos de uso (lo que hace el sistema)
    ├── createtodo/
    │   └── CreateTodoUseCase.java       (Crea una tarea nueva)
    ├── gettodobyid/
    │   └── GetTodoByIdUseCase.java      (Busca una tarea por ID)
    ├── listtodos/
    │   └── ListTodosUseCase.java        (Lista todas las tareas)
    ├── updatetodo/
    │   └── UpdateTodoUseCase.java       (Actualiza una tarea)
    └── deletetodo/
        └── DeleteTodoUseCase.java       (Borra una tarea)
```

**Ventaja clave:** El dominio permanece inmutable ante cambios de tecnología. Cambiar de base de datos, agregar nuevos canales de entrada o modificar frameworks no afecta la lógica de negocio.

### Infrastructure Layer (Capa de Infraestructura)

Esta capa contiene las implementaciones técnicas que conectan el dominio con el mundo exterior:

```
infrastructure/
├── driven-adapters/        ← Cómo guardamos datos
│   └── jpa-repository/
│       ├── entity/
│       │   └── TodoEntity.java          (Tabla de base de datos)
│       ├── mapper/
│       │   └── TodoEntityMapper.java    (Convierte Entity ↔ Domain)
│       └── repository/
│           ├── SpringDataTodoRepository.java
│           └── JPARepositoryAdapter.java
│
└── entry-points/           ← Cómo entra la gente (API REST)
    └── api-rest/
        ├── controller/
        │   └── TodoController.java      (Los endpoints tipo /api/todos)
        ├── dto/
        │   ├── request/
        │   │   ├── CreateTodoRequest.java
        │   │   └── UpdateTodoRequest.java
        │   └── response/
        │       ├── TodoResponse.java
        │       ├── TodoDeletedResponse.java
        │       └── ErrorResponse.java
        ├── mapper/
        │   └── TodoApiMapper.java       (Convierte DTO ↔ Domain)
        └── exception/
            └── GlobalExceptionHandler.java
```

### Application Layer (Capa de Aplicación)

```
applications/app-service/
└── config/
    ├── UseCasesConfig.java              (Conecta todo)
    └── ObjectMapperConfig.java
```

## Implementación de Patrones y Principios

### Patrón Command/Query/Result (CQRS)

Se implementó el patrón CQRS para separar claramente las operaciones de lectura y escritura, utilizando objetos específicos para cada operación:

```java
// Enfoque tradicional con parámetros primitivos:
createTodo(String title, String description)

// Enfoque implementado con Command Pattern:
CreateTodoCommand command = CreateTodoCommand.builder()
    .title("Implementar microservicio")
    .description("Aplicar Clean Architecture")
    .build();
createTodoUseCase.execute(command);
```

**Beneficios:** Mayor claridad en las intenciones, facilidad para agregar validaciones, y evolución del código sin romper contratos existentes.

### Manejo de Excepciones Personalizadas

Se implementaron excepciones de dominio específicas que comunican claramente el contexto del error:

```java
// Cuando una tarea no existe:
throw new TodoNotFoundException(id);
// Genera: "Todo with id '5' not found"

// Cuando se intenta duplicar una tarea:
throw new TodoAlreadyExistsException(title);
// Genera: "Todo with title 'Implementar microservicio' already exists"
```

### Centralización de Constantes

Se eliminaron completamente los números mágicos y strings hardcodeados, centralizando todos los valores en enums y clases de constantes:

```java
// Enfoque sin constantes:
@Size(max = 100)  // Valor arbitrario sin contexto

// Enfoque implementado:
@Size(max = TodoConstants.MAX_TITLE_LENGTH)
// Valor con semántica clara y única fuente de verdad
```

**Ubicación de constantes:**
- `TodoConstants.java` - Valores numéricos de dominio
- `ExceptionMessages.java` - Mensajes de error
- `ValidationMessages.java` - Mensajes de validación

### Mapeo Automático con MapStruct

Se implementó MapStruct para la transformación automática entre capas, evitando código boilerplate y errores de mapeo manual:

```java
@Mapper(componentModel = "spring")
public interface TodoApiMapper {
    // Request → Command
    CreateTodoCommand toCommand(CreateTodoRequest request);

    // Domain → Response
    TodoResponse toResponse(Todo todo);

    // Lista completa
    List<TodoResponse> toResponseList(List<Todo> todos);
}
```

**Ventaja:** El controlador nunca accede directamente al dominio. Todas las transformaciones pasan por DTOs, manteniendo la separación de capas.

### Cobertura de Testing

Se implementó una suite completa de pruebas unitarias para cada caso de uso:

```
domain/usecase/src/test/java/
├── CreateTodoUseCaseTest.java      (3 escenarios de prueba)
├── GetTodoByIdUseCaseTest.java     (2 escenarios de prueba)
├── UpdateTodoUseCaseTest.java      (5 escenarios de prueba)
├── DeleteTodoUseCaseTest.java      (2 escenarios de prueba)
└── ListTodosUseCaseTest.java       (4 escenarios de prueba)
```

**Métricas de Calidad:**
- Cobertura de líneas: 100% en capa de casos de uso
- Mutation testing: 83% (15/18 mutantes eliminados)
- Total de tests unitarios: 16 casos de prueba

## Configuración de Entornos

### Entorno de Desarrollo (H2)

Por defecto, el proyecto utiliza H2, una base de datos en memoria ideal para desarrollo rápido:

```bash
./gradlew bootRun
```

La aplicación estará disponible en: http://localhost:8080

### Entorno Docker (PostgreSQL)

Se proporciona configuración de Docker Compose para ejecutar el proyecto con PostgreSQL:

```bash
# 1. Levantar PostgreSQL
docker-compose up -d

# 2. Correr la app con perfil docker
./gradlew bootRun --args='--spring.profiles.active=docker'
```

**Implementación:** El archivo `application.yaml` define dos perfiles de Spring:

```yaml
spring:
  profiles:
    active: dev  # Por defecto usa H2

---
# Perfil dev = H2 en memoria
spring:
  config:
    activate:
      on-profile: dev
  datasource:
    url: jdbc:h2:mem:tododb

---
# Perfil docker = PostgreSQL real
spring:
  config:
    activate:
      on-profile: docker
  datasource:
    url: jdbc:postgresql://postgres:5432/tododb
    username: credilya
    password: credilya123
```

## API REST Endpoints

### POST /api/todos
Crea una nueva tarea en el sistema.
```json
{
  "title": "Estudiar Clean Architecture",
  "description": "Repasar el proyecto del reto"
}
```

**Respuesta:**
```json
{
  "id": 1,
  "title": "Estudiar Clean Architecture",
  "description": "Repasar el proyecto del reto",
  "status": "PENDING",
  "createdAt": "2025-10-05T10:30:00",
  "updatedAt": "2025-10-05T10:30:00"
}
```

### GET /api/todos
Obtiene el listado completo de tareas.

```http
GET /api/todos
```

Permite filtrado por estado mediante query parameter:
```http
GET /api/todos?status=IN_PROGRESS
```

### GET /api/todos/{id}
Obtiene una tarea específica por su identificador.

```http
GET /api/todos/1
```

### PUT /api/todos/{id}
Actualiza una tarea existente.
```json
{
  "title": "Estudiar Clean Architecture",
  "description": "Ya lo entendí mejor",
  "status": "COMPLETED"
}
```

### DELETE /api/todos/{id}
Elimina una tarea del sistema.

```http
DELETE /api/todos/1
```

Respuesta exitosa (200 OK):
```json
{
  "id": 1,
  "message": "Todo successfully deleted"
}
```

## Comandos de Verificación

### Compilación y Ejecución de Tests
```bash
./gradlew clean build
```

### Ejecución de Tests Unitarios
```bash
./gradlew test
```

### Ver cobertura de tests
```bash
./gradlew jacocoTestReport
# Abre: build/reports/jacocoMergedReport/html/index.html
```

### Mutation testing (tests de los tests)
```bash
./gradlew pitest
# Abre: build/reports/pitest/index.html
```

## Checklist del reto (Todo cumplido)

- [x] Casos de uso separados (5 archivos)
- [x] Commands, Queries y Results
- [x] DTOs con MapStruct
- [x] Excepciones personalizadas
- [x] Constantes centralizadas (CERO strings/números quemados)
- [x] Tests unitarios (10 tests, 100% coverage)
- [x] Docker con PostgreSQL
- [x] Clean Architecture estricta (plugin de Bancolombia pasa)

## Tecnologías usadas

- **Java 21** - El lenguaje
- **Spring Boot 3.5.4** - Framework
- **Gradle 8.14.3** - Construcción del proyecto
- **Clean Architecture Plugin** - Plugin de Bancolombia
- **MapStruct** - Mapeo de objetos
- **Lombok** - Menos código boilerplate
- **JPA + Hibernate** - Persistencia
- **H2** - Base de datos en memoria (dev)
- **PostgreSQL** - Base de datos real (docker)
- **JUnit 5 + Mockito** - Tests
- **Pitest** - Mutation testing
- **JaCoCo** - Cobertura de código

## Aprendizajes

### 1. Clean Architecture es genial porque:
- Cada cosa tiene su lugar
- Puedes cambiar tecnología sin tocar la lógica
- Los tests son más fáciles (mockeas interfaces, no clases concretas)

### 2. Commands/Queries/Results son súper claros:
- **Command** = "Haz esto" (CreateTodoCommand)
- **Query** = "Dame esto" (GetTodoByIdQuery)
- **Result** = "Aquí está" (TodoDeletedResult)

## ¿Qué aprendí?

1. **Separación de responsabilidades**: Cada capa hace UNA cosa y la hace bien
2. **Testear es fácil**: Como todo está separado, mockear es pan comido
3. **Constantes everywhere**: Hace el código más mantenible
4. **Hexagonal Architecture**: El dominio es el rey, todo lo demás es reemplazable
5. **MapStruct**: Nunca más escribiré mapeos a mano
