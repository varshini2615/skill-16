package com.studentapp.controller;

import com.studentapp.model.Student;
import com.studentapp.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Student CRUD Operations.
 * All endpoints documented with OpenAPI/Swagger annotations.
 */
@RestController
@RequestMapping("/students")
@Tag(name = "Student Management", description = "APIs for managing students - Create, Read, Update, Delete")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ─────────────────────────────────────────────────────────────────────────
    // POST /students → Add a new student
    // ─────────────────────────────────────────────────────────────────────────
    @Operation(
        summary = "Add a new student",
        description = "Creates a new student record. All fields (name, email, course) are required. Email must be unique."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Student created successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Student.class),
                examples = @ExampleObject(value = """
                    {
                      "id": 1,
                      "name": "Rahul Sharma",
                      "email": "rahul.sharma@example.com",
                      "course": "Full Stack Application Development"
                    }
                """)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Validation failed - missing or invalid fields",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    {
                      "timestamp": "2024-01-15T10:30:00",
                      "status": 400,
                      "error": "Validation Failed",
                      "fieldErrors": {
                        "email": "Email should be valid",
                        "name": "Name is mandatory"
                      }
                    }
                """)
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Email already exists in the system",
            content = @Content(mediaType = "application/json")
        )
    })
    @PostMapping
    public ResponseEntity<Student> addStudent(
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Student object to be created",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = Student.class),
                    examples = @ExampleObject(value = """
                        {
                          "name": "Rahul Sharma",
                          "email": "rahul.sharma@example.com",
                          "course": "Full Stack Application Development"
                        }
                    """)
                )
            )
            @RequestBody Student student) {
        Student saved = studentService.addStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // GET /students → Retrieve all students
    // ─────────────────────────────────────────────────────────────────────────
    @Operation(
        summary = "Retrieve all students",
        description = "Returns a list of all students currently in the system. Returns an empty list if no students exist."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "List of students retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    [
                      {
                        "id": 1,
                        "name": "Rahul Sharma",
                        "email": "rahul.sharma@example.com",
                        "course": "Full Stack Application Development"
                      },
                      {
                        "id": 2,
                        "name": "Priya Patel",
                        "email": "priya.patel@example.com",
                        "course": "Data Science"
                      }
                    ]
                """)
            )
        )
    })
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // GET /students/{id} → Retrieve student by ID
    // ─────────────────────────────────────────────────────────────────────────
    @Operation(
        summary = "Retrieve a student by ID",
        description = "Returns a single student by their unique ID. Returns 404 if student does not exist."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Student found and returned successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Student.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found with the given ID",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    {
                      "timestamp": "2024-01-15T10:30:00",
                      "status": 404,
                      "error": "Not Found",
                      "message": "Student not found with ID: 999"
                    }
                """)
            )
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "Unique ID of the student to retrieve", example = "1", required = true)
            @PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // PUT /students/{id} → Update student
    // ─────────────────────────────────────────────────────────────────────────
    @Operation(
        summary = "Update an existing student",
        description = "Updates all details of a student by their ID. All fields must be provided. Returns 404 if student not found."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Student updated successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Student.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid input data / validation failed",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found with the given ID",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    {
                      "timestamp": "2024-01-15T10:30:00",
                      "status": 404,
                      "error": "Not Found",
                      "message": "Student not found with ID: 999"
                    }
                """)
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Email already in use by another student",
            content = @Content(mediaType = "application/json")
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "ID of the student to update", example = "1", required = true)
            @PathVariable Long id,
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Updated student details",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = Student.class),
                    examples = @ExampleObject(value = """
                        {
                          "name": "Rahul Kumar Sharma",
                          "email": "rahul.kumar@example.com",
                          "course": "Cloud Computing"
                        }
                    """)
                )
            )
            @RequestBody Student student) {
        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updated);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // DELETE /students/{id} → Delete student
    // ─────────────────────────────────────────────────────────────────────────
    @Operation(
        summary = "Delete a student by ID",
        description = "Permanently deletes a student record by their unique ID. Returns 404 if the student does not exist."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Student deleted successfully",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = "\"Student with ID 1 deleted successfully.\"")
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found with the given ID",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    {
                      "timestamp": "2024-01-15T10:30:00",
                      "status": 404,
                      "error": "Not Found",
                      "message": "Student not found with ID: 999"
                    }
                """)
            )
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @Parameter(description = "ID of the student to delete", example = "1", required = true)
            @PathVariable Long id) {
        String message = studentService.deleteStudent(id);
        return ResponseEntity.ok(message);
    }
}
