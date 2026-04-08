package com.studentapp.repository;

import com.studentapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Student CRUD operations.
 * Extends JpaRepository to inherit standard DB methods.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Check if a student with the given email already exists
    boolean existsByEmail(String email);

    // Find student by email
    Optional<Student> findByEmail(String email);
}
