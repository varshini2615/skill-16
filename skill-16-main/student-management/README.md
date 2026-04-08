# 📚 Student Management System – SKILL 16
## Swagger/OpenAPI Documentation Integration

---

## 🚀 Quick Start

```bash
# Clone or extract project
cd student-management

# Run the application
./mvnw spring-boot:run
```

Then open: **http://localhost:8080/swagger-ui/index.html**

---

## 📋 API Endpoints

| Method   | Endpoint           | Description           |
|----------|--------------------|-----------------------|
| `POST`   | `/students`        | Add a new student     |
| `GET`    | `/students`        | Get all students      |
| `GET`    | `/students/{id}`   | Get student by ID     |
| `PUT`    | `/students/{id}`   | Update student        |
| `DELETE` | `/students/{id}`   | Delete student        |

---

## 🔗 Important URLs

| URL                                              | Description         |
|--------------------------------------------------|---------------------|
| http://localhost:8080/swagger-ui/index.html      | Swagger UI          |
| http://localhost:8080/v3/api-docs                | OpenAPI JSON Spec   |
| http://localhost:8080/h2-console                 | H2 Database Console |

---

## 📦 Dependencies Added (pom.xml)

```xml
<!-- SpringDoc OpenAPI - Swagger UI for Spring Boot 3.x -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.3.0</version>
</dependency>
```

---

## 🏗️ Project Structure

```
student-management/
├── pom.xml
└── src/
    └── main/
        ├── java/com/studentapp/
        │   ├── StudentManagementApplication.java  ← Main class
        │   ├── config/
        │   │   └── SwaggerConfig.java             ← OpenAPI config
        │   ├── controller/
        │   │   └── StudentController.java         ← REST endpoints + Swagger annotations
        │   ├── model/
        │   │   └── Student.java                   ← Entity + Schema annotations
        │   ├── repository/
        │   │   └── StudentRepository.java         ← JPA Repository
        │   ├── service/
        │   │   └── StudentService.java            ← Business logic
        │   └── exception/
        │       ├── StudentNotFoundException.java
        │       └── GlobalExceptionHandler.java
        └── resources/
            ├── application.properties             ← Config + Swagger settings
            └── data.sql                           ← Sample data
```

---

## 🧪 Testing via Swagger UI

1. Open Swagger UI
2. Click on any endpoint (e.g., `POST /students`)
3. Click **"Try it out"**
4. Fill in the request body
5. Click **"Execute"**
6. View the response below

---

*SKILL-16 | FSAD Workbook | 24SDCS02*
