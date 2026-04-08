package com.studentapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Swagger / OpenAPI Configuration Class
 * Customizes the API documentation metadata shown in Swagger UI.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management System API")
                        .version("1.0.0")
                        .description("""
                                ## Student CRUD REST API Documentation
                                
                                This API provides complete **CRUD** (Create, Read, Update, Delete) operations
                                for managing student records in the Student Management System.
                                
                                ### Available Operations:
                                - **POST** `/students` → Add a new student
                                - **GET** `/students` → Retrieve all students
                                - **GET** `/students/{id}` → Retrieve student by ID
                                - **PUT** `/students/{id}` → Update student details
                                - **DELETE** `/students/{id}` → Delete a student
                                
                                ### Student Fields:
                                | Field  | Type   | Required | Description              |
                                |--------|--------|----------|--------------------------|
                                | id     | Long   | Auto     | Auto-generated unique ID |
                                | name   | String | Yes      | Student full name        |
                                | email  | String | Yes      | Unique email address     |
                                | course | String | Yes      | Enrolled course name     |
                                
                                > **SKILL-16** | Full Stack Application Development | FSAD Workbook
                                """)
                        .contact(new Contact()
                                .name("FSAD Team")
                                .email("fsad-support@college.edu")
                                .url("https://college.edu/fsad"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Local Development Server")
                ));
    }
}
