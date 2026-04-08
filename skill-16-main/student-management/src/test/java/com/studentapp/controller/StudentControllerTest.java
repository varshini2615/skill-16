package com.studentapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studentapp.model.Student;
import com.studentapp.service.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllStudents() throws Exception {
        Student s1 = new Student("Rahul", "rahul@test.com", "FSAD");
        s1.setId(1L);
        Student s2 = new Student("Priya", "priya@test.com", "DS");
        s2.setId(2L);
        List<Student> students = Arrays.asList(s1, s2);

        Mockito.when(studentService.getAllStudents()).thenReturn(students);

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Rahul"));
    }

    @Test
    public void testAddStudent() throws Exception {
        Student student = new Student("Test Student", "test@example.com", "Java");
        student.setId(10L);

        Mockito.when(studentService.addStudent(Mockito.any())).thenReturn(student);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Student"));
    }

    @Test
    public void testGetStudentById() throws Exception {
        Student student = new Student("Arjun", "arjun@test.com", "Cloud");
        student.setId(3L);

        Mockito.when(studentService.getStudentById(3L)).thenReturn(student);

        mockMvc.perform(get("/students/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("arjun@test.com"));
    }

    @Test
    public void testDeleteStudent() throws Exception {
        Mockito.when(studentService.deleteStudent(1L))
                .thenReturn("Student with ID 1 deleted successfully.");

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk());
    }
}
