package com.studentapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Student Management System.
 *
 * After startup, access Swagger UI at:
 *   → http://localhost:8080/swagger-ui/index.html
 *   → http://localhost:8080/swagger-ui.html (redirects)
 *
 * OpenAPI JSON spec at:
 *   → http://localhost:8080/v3/api-docs
 */
@SpringBootApplication
public class StudentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("\n✅ Student Management System Started!");
        System.out.println("📖 Swagger UI: http://localhost:8080/swagger-ui/index.html");
        System.out.println("📄 API Docs:   http://localhost:8080/v3/api-docs\n");
    }
}
