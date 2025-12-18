package org.example.service;

import org.example.model.Teacher;
import org.example.repository.TeacherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TeacherService.
 */
class TeacherServiceTest {
    private TeacherService teacherService;

    @BeforeEach
    void setUp() {
        teacherService = new TeacherService();
        TeacherRepository.getInstance().clear();
    }

    @Test
    void testCreateTeacher_Success() {
        Teacher teacher = teacherService.createTeacher(
            "Alice", "Johnson", "alice@nursery.com",
            "555-1234", "Early Childhood Education", "Preschool A"
        );

        assertNotNull(teacher);
        assertNotNull(teacher.getTeacherId());
        assertTrue(teacher.getTeacherId().startsWith("TCH-"));
        assertEquals("Alice", teacher.getFirstName());
        assertEquals("Johnson", teacher.getLastName());
    }

    @Test
    void testCreateTeacher_InvalidEmail_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            teacherService.createTeacher(
                "Alice", "Johnson", "invalid-email",
                "555-1234", "Early Childhood Education", "Preschool A"
            );
        });
    }

    @Test
    void testGetTeacherById_NotFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            teacherService.getTeacherById("NONEXISTENT");
        });
    }

    @Test
    void testDeleteTeacher_Success() {
        Teacher teacher = teacherService.createTeacher(
            "Alice", "Johnson", "alice@nursery.com",
            "555-1234", "Early Childhood Education", "Preschool A"
        );

        boolean deleted = teacherService.deleteTeacher(teacher.getTeacherId());
        assertTrue(deleted);
        assertEquals(0, teacherService.getAllTeachers().size());
    }
}

