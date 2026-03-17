# Students - Exam Registration Management System

## Overview

**Students** is a Java-based web application built with servlets and Jakarta EE that manages university exam registrations. The system allows students to register for exams with built-in validation to prevent duplicate registrations for the same subject and stage.

## Project Structure

```
Students/
├── pom.xml                          # Maven configuration
├── src/
│   └── main/
│       ├── java/com/university/
│       │   ├── model/               # Data models
│       │   │   ├── ExamRegistration.java
│       │   │   └── RegistrationList.java
│       │   ├── servlets/            # HTTP request handlers
│       │   │   ├── ExamRegistrationServlet.java
│       │   │   ├── ShowExamsServlet.java
│       │   │   └── ViewExamServlet.java
│       │   └── store/               # Data persistence layer
│       │       └── DataStore.java
│       └── webapp/
│           ├── index.jsp            # Homepage
│           └── WEB-INF/
│               └── web.xml          # Deployment descriptor
└── target/                          # Compiled artifacts
```

## Key Features

### 1. **Exam Registration**
   - Students can register for exams using XML payloads
   - Prevents duplicate registrations (same student, subject, and stage)
   - RESTful endpoint: `POST /exams`

### 2. **Registration Management**
   - View all registrations sorted by subject alphabetically
   - Query registrations by student ID
   - XML serialization/deserialization using JAXB

### 3. **Data Validation**
   - Thread-safe operations using `synchronized` methods
   - Validation against duplicate entries
   - HTTP status codes for result indication (200 OK, 400 Bad Request, 500 Error)

## Technology Stack

### Core Technologies
- **Java 8** - Programming language
- **Jakarta Servlet API 6.1.0** - HTTP request/response handling
- **Jakarta XML Binding (JAXB) 4.0.5** - XML serialization/deserialization
- **Maven 3.x** - Build and dependency management
- **JSP** - Server-side rendering

### Dependencies
```xml
<dependencies>
    <dependency>
        <groupId>jakarta.servlet</groupId>
        <artifactId>jakarta.servlet-api</artifactId>
        <version>6.1.0</version>
    </dependency>
    <dependency>
        <groupId>org.glassfish.jaxb</groupId>
        <artifactId>jaxb-runtime</artifactId>
        <version>4.0.5</version>
    </dependency>
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.13.1</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

## API Endpoints

### 1. Register for Exam
**Endpoint:** `POST /Students/exams`

**Content-Type:** `application/xml`

**Request Body Example:**
```xml
<registration>
    <studentId>S12345</studentId>
    <fullName>Ivan Petrov</fullName>
    <major>Computer Science</major>
    <stage>First</stage>
    <subject>Mathematics</subject>
</registration>
```

**Response (Success - 200 OK):**
```xml
<message>Успешно записване</message>
```

**Response (Duplicate Registration - 400 Bad Request):**
```xml
<message>Студентът вече е записан за този изпит на този етап!</message>
```

**Response (Error - 500 Server Error):**
```xml
<message>Грешка при обработката на данните</message>
```

---

### 2. View All Registrations
**Endpoint:** `GET /Students/exams/show`

**Content-Type:** `application/xml`

**Response Body Example:**
```xml
<registrations>
    <registration>
        <studentId>S12345</studentId>
        <fullName>Ivan Petrov</fullName>
        <major>Computer Science</major>
        <stage>First</stage>
        <subject>Mathematics</subject>
    </registration>
    <registration>
        <studentId>S67890</studentId>
        <fullName>Maria Ivanova</fullName>
        <major>Business Administration</major>
        <stage>Second</stage>
        <subject>Economics</subject>
    </registration>
</registrations>
```

**Note:** Registrations are returned sorted alphabetically by subject.

---

### 3. View Exam by ID
**Endpoint:** `GET /Students/view-exam` (Requires ViewExamServlet implementation)

**Description:** Retrieve exam registrations for a specific student.

## Data Models

### ExamRegistration
Represents a student's exam registration record.

**Fields:**
- `studentId` (String) - Unique student identifier
- `fullName` (String) - Student's full name
- `major` (String) - Field of study
- `stage` (String) - Academic stage (e.g., First, Second)
- `subject` (String) - Exam subject

### RegistrationList
Wrapper class for XML serialization of multiple registrations.

**Fields:**
- `list` (List<ExamRegistration>) - Collection of registrations

## DataStore Class

Thread-safe in-memory data persistence layer.

**Key Methods:**
- `boolean add(ExamRegistration)` - Adds a new registration with duplicate check
- `List<ExamRegistration> getAllSorted()` - Returns all registrations sorted by subject
- `List<ExamRegistration> getById(String id)` - Searches registrations by student ID

**Thread Safety:** All methods are `synchronized` to ensure thread-safe operations in concurrent environments.

## Building and Running

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- Servlet container (Tomcat 10+, compatible with Jakarta EE)

### Build
```bash
mvn clean package
```

This generates `Students.war` in the `target/` directory.

### Deploy
1. Copy `Students.war` to your servlet container's webapps directory
2. Start the container
3. Access the application at `http://localhost:8080/Students`

### Run Locally (Development)
```bash
mvn clean install
mvn jetty:run
```

## Usage Examples

### Example 1: Register a Student for an Exam
```bash
curl -X POST http://localhost:8080/Students/exams \
  -H "Content-Type: application/xml" \
  -d '<registration>
        <studentId>S001</studentId>
        <fullName>John Doe</fullName>
        <major>Engineering</major>
        <stage>First</stage>
        <subject>Physics</subject>
      </registration>'
```

### Example 2: Retrieve All Registrations
```bash
curl -X GET http://localhost:8080/Students/exams/show \
  -H "Accept: application/xml"
```

## Validation Rules

1. **Duplicate Prevention:** A student cannot register for the same subject on the same stage twice
2. **Required Fields:** All fields (studentId, fullName, major, stage, subject) are required
3. **Character Encoding:** UTF-8 is used for XML responses (supports Cyrillic text)

## Language Notes

The application includes user-facing messages in **Bulgarian** (Български):
- "Успешно записване" - Successful registration
- "Студентът вече е записан за този изпит на този етап!" - Student is already registered for this exam on this stage
- "Грешка при обработката на данните" - Error processing data

## Project Configuration

### Maven Compiler Settings
```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.source>8</maven.compiler.source>
    <maven.compiler.target>8</maven.compiler.target>
</properties>
```

### WAR Configuration
- **Final Name:** Students.war
- **Packaging:** WAR (Web Application Archive)

## Architecture

The application follows a layered architecture:

```
┌─────────────────────────────────────┐
│  Web Layer (JSP/HTML)               │
├─────────────────────────────────────┤
│  Servlet Layer                      │
│  - ExamRegistrationServlet          │
│  - ShowExamsServlet                 │
│  - ViewExamServlet                  │
├─────────────────────────────────────┤
│  Model Layer (JAXB Annotations)     │
│  - ExamRegistration                 │
│  - RegistrationList                 │
├─────────────────────────────────────┤
│  Data Store Layer                   │
│  - DataStore (In-Memory)            │
└─────────────────────────────────────┘
```

## License

This project is part of a university coursework assignment.

---

**Version:** 1.0-SNAPSHOT  
**Build Tool:** Maven  
**Last Updated:** March 2026

