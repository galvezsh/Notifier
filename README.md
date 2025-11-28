# 📝 Notifier - Reminder Management REST API

A production-ready REST API built with **Multi-Module Maven**, **Hexagonal Architecture** and **Domain-Driven Design (DDD)** principles, using **OpenLiberty**, **MicroProfile 7.0**, and **Jakarta EE 10**.

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/projects/jdk/21/)
[![Maven](https://img.shields.io/badge/Maven-Multi--Module-red.svg)](https://maven.apache.org/)
[![MicroProfile](https://img.shields.io/badge/MicroProfile-7.0-blue.svg)](https://microprofile.io/)
[![Jakarta EE](https://img.shields.io/badge/Jakarta_EE-10-green.svg)](https://jakarta.ee/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
  - [Multi-Module Maven](#multi-module-maven-structure)
  - [Hexagonal Architecture](#hexagonal-architecture-ports--adapters)
  - [Domain-Driven Design](#domain-driven-design-ddd)
  - [Layer Structure](#layer-structure)
- [Data Flow](#-data-flow)
- [Project Structure](#-project-structure)
- [Technologies](#-technologies)
- [Getting Started](#-getting-started)
- [API Endpoints](#-api-endpoints)
- [Configuration](#-configuration)
- [Common Issues](#-common-issues)
- [Development](#-development)

---

## 🎯 Overview

**Notifier** is a reminder management system that demonstrates professional enterprise-grade architecture patterns. The application allows users to create, read, update, and delete reminders with validation, persistence, and RESTful endpoints.

This project showcases **multi-module Maven architecture** with strict layer separation enforced at compile-time.

### Key Features

- ✅ **Multi-Module Maven** - Physical separation of layers with dependency enforcement
- ✅ **Hexagonal Architecture** - Clean separation of concerns with ports and adapters
- ✅ **Domain-Driven Design** - Rich domain model with value objects and invariants
- ✅ **REST API** - JAX-RS endpoints with OpenAPI documentation
- ✅ **Bean Validation** - Input validation at the boundary
- ✅ **JPA/EclipseLink** - Database persistence with automatic schema generation
- ✅ **CDI** - Dependency injection with Jakarta Contexts and Dependency Injection
- ✅ **MicroProfile** - Production-ready with built-in capabilities

---

## 🏗️ Architecture

### Multi-Module Maven Structure

The project uses **Maven multi-module architecture** to enforce strict layer separation at **compile-time**. Each architectural layer is a separate Maven module with explicit dependencies.

#### Module Overview

```
notifier (Parent POM)
├── domain          (Module 1) - Core business logic
├── application     (Module 2) - Use cases and ports
├── infrastructure  (Module 3) - External adapters
└── boot            (Module 4) - Application assembly
```

#### Module Dependencies

```
┌─────────────────────────────────────────┐
│  boot (WAR)                             │
│  - Depends on: ALL modules              │
│  - Contains: configs, main()            │
└────────┬─────────────────────┬──────────┘
         │                     │
         ▼                     ▼
┌────────────────┐    ┌────────────────────┐
│ infrastructure │    │   application      │
│ (JAR)          │◄───┤   (JAR)            │
│ - REST/JPA     │    │   - Use cases      │
│ - DTOs/Entity  │    │   - Ports          │
└────────┬───────┘    └────────┬───────────┘
         │                     │
         └──────────┬──────────┘
                    ▼
            ┌───────────────┐
            │   domain      │
            │   (JAR)       │
            │   - Models    │
            │   - VOs       │
            └───────────────┘
```

**Key Benefits:**

- ✅ **Compile-time enforcement** - Domain cannot import infrastructure (Maven will fail)
- ✅ **Independent testing** - Each module can be tested in isolation
- ✅ **Reusable modules** - Domain JAR can be used in other projects
- ✅ **Clear boundaries** - Physical separation mirrors logical architecture

---

### Hexagonal Architecture (Ports & Adapters)

The application follows **Hexagonal Architecture**, also known as **Ports and Adapters**, which ensures:

1. **Domain independence** - Business logic has no external dependencies
2. **Testability** - Each layer can be tested independently
3. **Flexibility** - Easy to swap implementations (e.g., change database, API protocol)
4. **Maintainability** - Clear boundaries and responsibilities

```
┌─────────────────────────────────────────────────────┐
│              INFRASTRUCTURE LAYER                   │
│                                                     │
│  ┌─────────────────┐         ┌─────────────────┐    │
│  │  REST Adapter   │         │  JPA Adapter    │    │
│  │  (Controller)   │         │  (Repository)   │    │
│  └────────┬────────┘         └────────▲────────┘    │
│           │                           │             │
│           │ calls                     │ calls       │
│           │                           │             │
└───────────┼───────────────────────────┼─────────────┘
            │                           │
            │                           │
┌───────────▼─────────────────────────────────────────┐
│              APPLICATION LAYER                      │
│                                                     │
│  ┌─────────────────┐         ┌─────────────────┐    │
│  │   Input Port    │         │  Output Port    │    │
│  │  (Use Cases)    │         │  (Repository    │    │
│  │                 │         │   Interface)    │    │
│  └────────┬────────┘         └────────▲────────┘    │
│           │                           │             │
│           │ implements                │ implements  │
│           ▼                           │             │
│  ┌──────────────────────────────────────────────┐   │
│  │          ReminderService                     │   │
│  │  - Orchestrates use cases                    │   │
│  │  - Manages transactions                      │   │
│  │  - Coordinates domain operations             │   │
│  └──────────────────┬───────────────────────────┘   │
└─────────────────────┼───────────────────────────────┘
                      │
                      │ uses
                      ▼
┌──────────────────────────────────────────────────────┐
│                 DOMAIN LAYER                         │
│                                                      │
│  ┌─────────────────────────────────────────────┐     │
│  │  ReminderModel (Aggregate Root)             │     │
│  │  - id, title, description, dueDate          │     │
│  │  - createdAt, modifiedAt, status            │     │
│  └─────────────────────────────────────────────┘     │
│                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌───────────┐   │
│  │ReminderTitle │  │ReminderDesc  │  │DueDate    │   │
│  │(Value Object)│  │(Value Object)│  │(V.Object) │   │
│  └──────────────┘  └──────────────┘  └───────────┘   │
│                                                      │
│  ┌─────────────────┐                                 │
│  │ ReminderStatus  │                                 │
│  │ (Enum)          │                                 │
│  └─────────────────┘                                 │
└──────────────────────────────────────────────────────┘
```

---

### Domain-Driven Design (DDD)

The domain layer implements key DDD tactical patterns:

#### **1. Value Objects**

Immutable objects that represent domain concepts with built-in validation:

```java
public record ReminderTitle(String value) {
    public ReminderTitle {
        Objects.requireNonNull(value);
        if (value.isBlank()) 
            throw new IllegalArgumentException("Title cannot be blank");
        if (value.length() > 120) 
            throw new IllegalArgumentException("Title is too long");
    }
}
```

**Benefits:**
- ✅ Encapsulate validation logic
- ✅ Immutable and thread-safe
- ✅ Self-documenting domain concepts
- ✅ Type safety (can't confuse title with description)

#### **2. Entities**

Objects with identity that encapsulate business rules:

```java
@Data
@AllArgsConstructor
public class ReminderModel {
    private Long id;                      // Identity
    private ReminderTitle title;           // Value Object
    private ReminderDescription description; // Value Object
    private ReminderDueDate dueDate;       // Value Object
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
    private ReminderStatus status;         // Enum
}
```

#### **3. Aggregates**

`ReminderModel` acts as an **Aggregate Root**, controlling access to its value objects and maintaining invariants.

---

### Layer Structure

The application is organized into three main layers:

#### **1. Domain Layer** (`domain/`)

**Responsibility:** Pure business logic, no external dependencies

**Components:**
- **Entities:** `ReminderModel`
- **Value Objects:** `ReminderTitle`, `ReminderDescription`, `ReminderDueDate`
- **Enums:** `ReminderStatus`

**Rules:**
- ❌ NO dependencies on application or infrastructure
- ❌ NO annotations from frameworks
- ✅ Only standard Java and domain concepts

---

#### **2. Application Layer** (`application/`)

**Responsibility:** Orchestrate use cases and coordinate domain operations

**Components:**

**Input Ports (Use Cases):**
```java
public interface ReminderUseCases {
    List<ReminderModel> getAll();
    Optional<ReminderModel> getOne(Long id);
    ReminderModel save(ReminderModel request);
    Optional<ReminderModel> update(ReminderModel request);
    Optional<ReminderModel> patch(Long id, ReminderStatus status);
    boolean delete(Long id);
}
```

**Output Ports:**
```java
public interface ReminderRepositoryPort {
    List<ReminderModel> getAll();
    Optional<ReminderModel> getOne(Long id);
    ReminderModel save(ReminderModel request);
    // ... more methods
}
```

**Service Implementation:**
```java
@ApplicationScoped
public class ReminderService implements ReminderUseCases {
    @Inject
    private ReminderRepositoryPort reminderRepositoryPort;
    
    @Override
    public ReminderModel save(ReminderModel request) {
        request.setStatus(ReminderStatus.ACTIVE);  // Business rule: new reminders are ACTIVE
        request.setCreatedAt(LocalDateTime.now());
        request.setModifiedAt(LocalDateTime.now());
        return reminderRepositoryPort.save(request);
    }
}
```

**Rules:**
- ✅ Depends on domain layer
- ✅ Defines ports (interfaces)
- ❌ NO framework-specific code (except CDI annotations)

---

#### **3. Infrastructure Layer** (`infrastructure/`)

**Responsibility:** Implement adapters for external systems

**Input Adapter - REST Controller:**
```java
@Path("/api/reminders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReminderController {
    @Inject
    private ReminderUseCases reminderUseCases;
    
    @POST
    public Response create(@Valid CreateReminderRequest request) {
        ReminderModel model = ReminderMapper.toDomain(request);
        ReminderModel created = reminderUseCases.save(model);
        ReminderResponse response = ReminderMapper.toResponse(created);
        return Response.status(201).entity(response).build();
    }
}
```

**Output Adapter - JPA Repository:**
```java
@ApplicationScoped
public class ReminderRepository implements ReminderRepositoryPort {
    @PersistenceContext(unitName = "notifierJpa")
    private EntityManager entityManager;
    
    @Override
    @Transactional
    public ReminderModel save(ReminderModel model) {
        ReminderEntity entity = ReminderMapper.toEntity(model);
        entityManager.persist(entity);
        entityManager.flush();
        return ReminderMapper.toDomain(entity);
    }
}
```

**Components:**
- **Adapters (in):** `ReminderController` - REST endpoints
- **Adapters (out):** `ReminderRepository` - JPA persistence
- **DTOs:** `CreateReminderRequest`, `UpdateReminderRequest`, `ReminderResponse`
- **Entities (JPA):** `ReminderEntity`
- **Mappers:** `ReminderMapper` - Convert between layers

---

## 🔄 Data Flow

### Complete Request Flow Example: Creating a Reminder

Let's trace a **POST request** through all layers:

```
1. HTTP Request
   ↓
   POST /notifier/api/reminders
   Content-Type: application/json
   {
     "title": "Team Meeting",
     "description": "Quarterly review",
     "dueDate": "2025-12-31T15:00:00"
   }
```

#### **Step 1: Infrastructure - REST Adapter (Entry Point)**

```java
// ReminderController.java - Line 94
@POST
public Response create(@Valid CreateReminderRequest request) {
    // 1.1: Bean Validation executes
    //      @NotBlank checks title
    //      @Future checks dueDate is in the future
    
    // 1.2: Map DTO → Domain Model
    ReminderModel reminderModel = ReminderMapper.toDomain(request);
```

**Mapper converts DTO to Domain:**
```java
// ReminderMapper.java - Line 17
public static ReminderModel toDomain(CreateReminderRequest request) {
    return new ReminderModel(
        new ReminderTitle(request.title()),        // Value Object creation
        new ReminderDescription(request.description()),
        new ReminderDueDate(request.dueDate())
    );
}
```

**Value Objects validate during construction:**
```java
// ReminderTitle.java
public record ReminderTitle(String value) {
    public ReminderTitle {
        Objects.requireNonNull(value);
        if (value.isBlank()) throw new IllegalArgumentException(...);
        if (value.length() > 120) throw new IllegalArgumentException(...);
    }
}
```

#### **Step 2: Application - Service (Use Case Orchestration)**

```java
// ReminderController.java - Line 99
ReminderModel created = reminderUseCases.save(reminderModel);
```

Service receives domain model and adds metadata:
```java
// ReminderService.java - Line 36
@Override
public ReminderModel save(ReminderModel request) {
    // 2.1: Set initial status to ACTIVE (business rule)
    request.setStatus(ReminderStatus.ACTIVE);
    
    // 2.2: Add timestamps (application concern)
    request.setCreatedAt(LocalDateTime.now());
    request.setModifiedAt(LocalDateTime.now());
    
    // 2.3: Delegate to repository (output port)
    return reminderRepositoryPort.save(request);
}
```

#### **Step 3: Infrastructure - JPA Adapter (Persistence)**

```java
// ReminderRepository.java - Line 51
@Override
@Transactional
public ReminderModel save(ReminderModel model) {
    // 3.1: Map Domain Model → JPA Entity
    ReminderEntity entity = ReminderMapper.toEntity(model);
```

**Mapper extracts values from Value Objects:**
```java
// ReminderMapper.java - Line 52
public static ReminderEntity toEntity(ReminderModel model) {
    return new ReminderEntity(
        model.getId(),
        model.getTitle().value(),           // Extract from Value Object
        model.getDescription() != null ? 
            model.getDescription().value() : null,
        model.getDueDate().value(),
        model.getCreatedAt(),
        model.getModifiedAt(),
        model.getStatus()
    );
}
```

**Persist to database:**
```java
// ReminderRepository.java - Line 55
    entityManager.persist(entity);   // INSERT INTO reminders...
    entityManager.flush();           // Force ID generation
    
    // 3.2: Map JPA Entity → Domain Model (with generated ID)
    return ReminderMapper.toDomain(entity);
}
```

#### **Step 4: Application - Return to Service**

```java
// ReminderService.java - Line 40
    return reminderRepositoryPort.save(request);
}  // Returns ReminderModel with ID populated
```

#### **Step 5: Infrastructure - REST Adapter (Response)**

```java
// ReminderController.java - Line 102
    ReminderResponse response = ReminderMapper.toResponse(created);
    return Response.status(Response.Status.CREATED).entity(response).build();
}
```

**Mapper converts Domain Model to DTO:**
```java
// ReminderMapper.java - Line 37
public static ReminderResponse toResponse(ReminderModel model) {
    return new ReminderResponse(
        model.getId(),                    // Now has generated ID
        model.getTitle().value(),
        model.getDescription() != null ? model.getDescription().value() : null,
        model.getDueDate().value(),
        model.getCreatedAt(),
        model.getModifiedAt(),
        model.getStatus()
    );
}
```

#### **Step 6: HTTP Response**

```json
HTTP 201 Created
Content-Type: application/json

{
  "id": 1,
  "title": "Team Meeting",
  "description": "Quarterly review",
  "dueDate": "2025-12-31T15:00:00",
  "createdAt": "2025-11-27T19:24:57",
  "modifiedAt": "2025-11-27T19:24:57",
  "status": "ACTIVE"
}
```

---

### Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────┐
│ 1. REST ADAPTER (Infrastructure In)                          │
│    ReminderController.create()                              │
│    ├─ Receives: CreateReminderRequest (DTO)                 │
│    ├─ Validates: @Valid bean validation                     │
│    └─ Maps: DTO → ReminderModel (Domain)                    │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│ 2. APPLICATION LAYER                                         │
│    ReminderService.save()                                   │
│    ├─ Receives: ReminderModel (Domain)                      │
│    ├─ Sets status: ACTIVE (business rule)                   │
│    ├─ Enriches: Adds createdAt, modifiedAt                  │
│    └─ Calls: reminderRepositoryPort.save()                  │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│ 3. JPA ADAPTER (Infrastructure Out)                          │
│    ReminderRepository.save()                                │
│    ├─ Maps: ReminderModel → ReminderEntity (JPA)            │
│    ├─ Persists: entityManager.persist()                     │
│    ├─ Flushes: Generate ID from database                    │
│    └─ Maps back: ReminderEntity → ReminderModel             │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│ 4. DATABASE                                                  │
│    INSERT INTO reminders (...) VALUES (...)                 │
│    Returns generated ID                                     │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼ (returns through layers)
┌─────────────────────────────────────────────────────────────┐
│ 5. REST ADAPTER (Response)                                   │
│    ReminderController.create()                              │
│    ├─ Maps: ReminderModel → ReminderResponse (DTO)          │
│    └─ Returns: HTTP 201 with JSON response                  │
└─────────────────────────────────────────────────────────────┘
```

---

## 📁 Project Structure

### Multi-Module Layout

```
notifier/                                # Root Project (Parent POM)
├── pom.xml                              # Parent POM - manages versions
│
├── domain/                              # MODULE 1: Domain Layer (JAR)
│   ├── pom.xml                          # Domain module POM
│   └── src/main/java/com/galvezsh/notifier/
│       ├── model/
│       │   ├── ReminderModel.java       # Aggregate Root
│       │   └── ReminderStatus.java      # Enum
│       └── valueObjects/
│           ├── ReminderTitle.java       # Value Object
│           ├── ReminderDescription.java # Value Object
│           └── ReminderDueDate.java     # Value Object
│
├── application/                         # MODULE 2: Application Layer (JAR)
│   ├── pom.xml                          # Application module POM
│   └── src/main/java/com/galvezsh/notifier/
│       ├── ports/
│       │   ├── in/
│       │   │   └── ReminderUseCases.java       # Input Port
│       │   └── out/
│       │       └── ReminderRepositoryPort.java # Output Port
│       └── service/
│           └── ReminderService.java            # Use Case Impl
│
├── infrastructure/                      # MODULE 3: Infrastructure Layer (JAR)
│   ├── pom.xml                          # Infrastructure module POM
│   └── src/main/java/com/galvezsh/notifier/
│       ├── adapters/
│       │   ├── in/rest/
│       │   │   ├── ReminderController.java   # REST Adapter
│       │   │   └── dto/
│       │   │       ├── CreateReminderRequest.java
│       │   │       ├── UpdateReminderRequest.java
│       │   │       ├── PatchReminderRequest.java
│       │   │       └── ReminderResponse.java
│       │   └── out/persistence/
│       │       ├── ReminderRepository.java   # JPA Adapter
│       │       └── entity/
│       │           └── ReminderEntity.java   # JPA Entity
│       └── mappers/
│           └── ReminderMapper.java           # Layer Mappers
│
└── boot/                                # MODULE 4: Boot/Assembly (WAR)
    ├── pom.xml                          # Boot module POM (WAR packaging)
    └── src/main/
        ├── java/com/galvezsh/notifier/
        │   └── RestApplication.java     # JAX-RS Application
        ├── liberty/config/
        │   ├── server.xml               # OpenLiberty config
        │   └── bootstrap.properties     # Environment variables
        └── resources/META-INF/
            ├── persistence.xml          # JPA config
            └── microprofile-config.properties
```

### Package Structure

Each module uses the base package `com.galvezsh.notifier` without redundant layer names:

- **domain**: `com.galvezsh.notifier.model`, `com.galvezsh.notifier.valueObjects`
- **application**: `com.galvezsh.notifier.ports.in`, `com.galvezsh.notifier.service`
- **infrastructure**: `com.galvezsh.notifier.adapters.in.rest`, `com.galvezsh.notifier.adapters.out.persistence`
- **boot**: `com.galvezsh.notifier`

---

## 🛠️ Technologies

| Category | Technology | Version |
|----------|-----------|---------|
| **Language** | Java | 21 |
| **Runtime** | OpenLiberty | Latest |
| **Framework** | MicroProfile | 7.0 |
| **API Standard** | Jakarta EE | 10.0 |
| **REST** | JAX-RS | 3.1 |
| **Dependency Injection** | CDI | 4.0 |
| **Validation** | Bean Validation | 3.0 |
| **Persistence** | JPA / EclipseLink | 3.1 |
| **Database** | MySQL | 9.0 |
| **Build Tool** | Maven | 3.x |
| **Utilities** | Lombok | 1.18.30 |

---

## 🚀 Getting Started

### Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- (Optional) **Docker** for containerized MySQL

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/notifier.git
cd notifier
```

### 2. Setup MySQL Database

Create the database (tables will be auto-generated):

```sql
CREATE DATABASE notifier_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configure Environment

Create `src/main/liberty/config/bootstrap.properties`:

```properties
# Database Configuration
DB_HOST=localhost
DB_PORT=3306
DB_NAME=notifier_db
DB_USER=root
DB_PASS=your_password

# Server Configuration
HTTP_PORT=9080
HTTPS_PORT=9443
```

### 4. Build and Run

**Multi-Module Build:**

```bash
# From root directory - builds ALL modules in order
mvn clean install

# This will:
# 1. Build domain JAR
# 2. Build application JAR (depends on domain)
# 3. Build infrastructure JAR (depends on domain + application)
# 4. Build boot WAR (depends on all modules)
```

**Run in Development Mode:**

```bash
# From root directory
mvn liberty:dev -pl boot

# Or from boot module
cd boot
mvn liberty:dev
```

**Production Mode:**

```bash
# Build WAR
mvn clean package

# Run
mvn liberty:run -pl boot
```

### 5. Verify Installation

```bash
curl http://localhost:9080/notifier/api/reminders
# Expected: []
```

The application will automatically:
- ✅ Create the `reminders` table
- ✅ Create database indexes (`idx_status`, `idx_due_date`)
- ✅ Start the REST API on port 9080

---

## 📡 API Endpoints

### Base URL
```
http://localhost:9080/notifier/api/reminders
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/` | List all reminders |
| `GET` | `/?status=ACTIVE` | Filter by status |
| `GET` | `/{id}` | Get reminder by ID |
| `POST` | `/` | Create new reminder |
| `PUT` | `/{id}` | Update reminder |
| `PATCH` | `/{id}` | Update status only |
| `DELETE` | `/{id}` | Delete reminder |

### Request/Response Examples

#### Create Reminder

```bash
POST /notifier/api/reminders
Content-Type: application/json

{
  "title": "Team Meeting",
  "description": "Quarterly review discussion",
  "dueDate": "2025-12-31T15:00:00"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "title": "Team Meeting",
  "description": "Quarterly review discussion",
  "dueDate": "2025-12-31T15:00:00",
  "createdAt": "2025-11-27T19:24:57",
  "modifiedAt": "2025-11-27T19:24:57",
  "status": null
}
```

> **Note:** The `status` field is automatically set to `ACTIVE` by the application service when creating a new reminder, even though it's not included in the request body. This is a business rule enforced in the `ReminderService.save()` method.

#### Update Status

```bash
PATCH /notifier/api/reminders/1/status
Content-Type: application/json

{
  "status": "COMPLETED"
}
```

#### List with Filter

```bash
GET /notifier/api/reminders?status=ACTIVE
```

### Status Values

- `ACTIVE` - Reminder is active
- `PAUSED` - Reminder is paused
- `COMPLETED` - Reminder is completed
- `CANCELLED` - Reminder is cancelled

---

## ⚠️ Common Issues

###  JPA Entity Not Found in Multi-Module (CRITICAL)

**Problem:**
```
Exception: Problem compiling [SELECT r FROM ReminderEntity r]
[14, 28] The abstract schema type 'ReminderEntity' is unknown.
```

**Root Cause:**

In multi-module Maven projects, JPA's automatic entity discovery (`<exclude-unlisted-classes>false</exclude-unlisted-classes>`) **does NOT work** across modules. JPA only scans the module where `persistence.xml` is located (boot module), not external modules (infrastructure module).

**Why This Happens:**
```
boot/persistence.xml scans → boot/src/**/*.class      ✅
                          ✗  infrastructure/src/**  ❌

ReminderEntity is in infrastructure module → NOT FOUND
```

**Solution:**

Explicitly list all JPA entities in `boot/src/main/resources/META-INF/persistence.xml`:

```xml
<persistence-unit name="notifierJpa" transaction-type="JTA">
    <jta-data-source>jdbc/myDS</jta-data-source>
    
    <!-- CRITICAL: Explicit entity listing for multi-module -->
    <class>com.galvezsh.notifier.adapters.out.persistence.entity.ReminderEntity</class>
    
    <!-- Disable auto-discovery (doesn't work across modules) -->
    <exclude-unlisted-classes>true</exclude-unlisted-classes>
    
    <!-- ... properties ... -->
</persistence-unit>
```

**Important Notes:**
- ✅ Every `@Entity` class MUST be listed in `<class>` tags
- ✅ Use fully qualified class names
- ✅ Set `<exclude-unlisted-classes>true</exclude-unlisted-classes>`
- ⚠️ When you create new `@Entity` classes, add them here or JPA won't recognize them

**Verification:**

After fixing, rebuild and test:
```bash
mvn clean install
mvn liberty:dev -pl boot

# Test
curl http://localhost:9080/notifier/api/reminders
```

---

## ⚙️ Configuration

### Multi-Module Build Commands

**Build entire project:**
```bash
# From root directory - builds ALL modules in dependency order
mvn clean install
```

**Run application:**
```bash
# Development mode (from root)
mvn liberty:dev -pl boot

# Or from boot directory
cd boot
mvn liberty:dev
```

### JPA Configuration (`persistence.xml`)

```xml
<property name="eclipselink.ddl-generation" value="create-or-extend-tables"/>
```

**Options:**
- `none` - No schema generation (production)
- `create-tables` - Create new tables only
- `create-or-extend-tables` - Create or update (development)
- `drop-and-create-tables` - Drop and recreate (testing)

### Database Indexes

Automatically created for performance:

```java
@Table(name = "reminders", indexes = {
    @Index(name = "idx_status", columnList = "status"),
    @Index(name = "idx_due_date", columnList = "dueDate")
})
```

---

## 💻 Development

### Running Tests

```bash
mvn test
```

### Hot Reload (Development Mode)

```bash
mvn liberty:dev
```

Changes to Java files are automatically detected and reloaded.

### Building for Production

```bash
mvn clean package
```

Output: `target/notifier.war`

### Code Quality

The project follows:
- ✅ **SOLID principles**
- ✅ **Clean Architecture**
- ✅ **Hexagonal Architecture**
- ✅ **Domain-Driven Design**

---

## 📚 Architecture Benefits

### Why Hexagonal Architecture?

1. **Testability**: Each layer can be tested independently
2. **Flexibility**: Easy to change databases, APIs, or frameworks
3. **Maintainability**: Clear separation of concerns
4. **Business Focus**: Domain logic is isolated and independent

### Why DDD?

1. **Rich Domain Model**: Business logic in domain, not in services
2. **Ubiquitous Language**: Code reflects business terminology
3. **Validation**: Domain objects enforce their own invariants
4. **Type Safety**: Value Objects prevent primitive obsession

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Galvezsh**

- GitHub: [@galvezsh](https://github.com/galvezsh)

---

## 🙏 Acknowledgments

- Inspired by Clean Architecture by Robert C. Martin
- Hexagonal Architecture pattern by Alistair Cockburn
- Domain-Driven Design by Eric Evans
- MicroProfile and Jakarta EE communities

---

**Built with ❤️ using Hexagonal Architecture + DDD**
