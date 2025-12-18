package org.example.service;

import org.example.model.Student;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for StudentService.
 * Tests various business logic scenarios.
 */
class StudentServiceTest {
    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService();
        // Clear repository before each test
        StudentRepository.getInstance().clear();
    }

    @Test
    void testCreateStudent_Success() {
        Student student = studentService.createStudent(
            "John", "Doe", LocalDate.of(2020, 5, 15),
            "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
        );

        assertNotNull(student);
        assertNotNull(student.getStudentId());
        assertTrue(student.getStudentId().startsWith("STU-"));
        assertEquals("John", student.getFirstName());
        assertEquals("Doe", student.getLastName());
    }

    @Test
    void testCreateStudent_EmptyFirstName_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentService.createStudent(
                "", "Doe", LocalDate.of(2020, 5, 15),
                "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
            );
        });
    }

    @Test
    void testCreateStudent_EmptyLastName_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentService.createStudent(
                "John", "", LocalDate.of(2020, 5, 15),
                "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
            );
        });
    }

    @Test
    void testGetStudentById_NotFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentService.getStudentById("NONEXISTENT");
        });
    }

    @Test
    void testDeleteStudent_Success() {
        Student student = studentService.createStudent(
            "John", "Doe", LocalDate.of(2020, 5, 15),
            "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
        );

        boolean deleted = studentService.deleteStudent(student.getStudentId());
        assertTrue(deleted);
        assertEquals(0, studentService.getAllStudents().size());
    }

    @Test
    void testGetStudentsByClass() {
        studentService.createStudent(
            "John", "Doe", LocalDate.of(2020, 5, 15),
            "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
        );
        studentService.createStudent(
            "Jane", "Smith", LocalDate.of(2020, 6, 20),
            "John Smith", "987-654-3210", "456 Oak St", "Preschool A"
        );
        studentService.createStudent(
            "Bob", "Johnson", LocalDate.of(2020, 7, 10),
            "Alice Johnson", "555-123-4567", "789 Pine St", "Preschool B"
        );

        assertEquals(2, studentService.getStudentsByClass("Preschool A").size());
        assertEquals(1, studentService.getStudentsByClass("Preschool B").size());
    }

    @Test
    void testCreateStudent_AgeAbove5_ThrowsException() {
        // Calculate a date that makes the student older than 5 years
        LocalDate dateOfBirth = LocalDate.now().minusYears(6);
        
        assertThrows(IllegalArgumentException.class, () -> {
            studentService.createStudent(
                "Old", "Student", dateOfBirth,
                "Parent Name", "123-456-7890", "123 Main St", "Preschool A"
            );
        });
    }

    @Test
    void testCreateStudent_AgeExactly5_Success() {
        // Student exactly 5 years old should be allowed
        LocalDate dateOfBirth = LocalDate.now().minusYears(5);
        
        Student student = studentService.createStudent(
            "Five", "YearsOld", dateOfBirth,
            "Parent Name", "123-456-7890", "123 Main St", "Preschool A"
        );

        assertNotNull(student);
        assertEquals("Five", student.getFirstName());
    }

    @Test
    void testUpdateStudent_AgeAbove5_ThrowsException() {
        // Create a valid student first
        Student student = studentService.createStudent(
            "Young", "Student", LocalDate.of(2020, 5, 15),
            "Parent Name", "123-456-7890", "123 Main St", "Preschool A"
        );

        // Try to update with age above 5
        student.setDateOfBirth(LocalDate.now().minusYears(6));
        
        assertThrows(IllegalArgumentException.class, () -> {
            studentService.updateStudent(student);
        });
    }
}

