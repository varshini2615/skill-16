package com.studentapp.service;

import com.studentapp.exception.StudentNotFoundException;
import com.studentapp.model.Student;
import com.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for Student business logic.
 */
@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ─── CREATE ──────────────────────────────────────────────────────────────
    public Student addStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        // Check if new email conflicts with another student
        if (!existing.getEmail().equals(updatedStudent.getEmail()) &&
                studentRepository.existsByEmail(updatedStudent.getEmail())) {
            throw new IllegalArgumentException("Email already in use: " + updatedStudent.getEmail());
        }

        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setCourse(updatedStudent.getCourse());

        return studentRepository.save(existing);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        studentRepository.delete(student);
        return "Student with ID " + id + " deleted successfully.";
    }
}
