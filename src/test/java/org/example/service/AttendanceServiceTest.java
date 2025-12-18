package org.example.service;

import org.example.model.Attendance;
import org.example.model.Student;
import org.example.repository.AttendanceRepository;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for AttendanceService.
 */
class AttendanceServiceTest {
    private AttendanceService attendanceService;
    private StudentService studentService;

    @BeforeEach
    void setUp() {
        attendanceService = new AttendanceService();
        studentService = new StudentService();
        AttendanceRepository.getInstance().clear();
        StudentRepository.getInstance().clear();
    }

    @Test
    void testMarkAttendance_Success() {
        Student student = studentService.createStudent(
            "John", "Doe", LocalDate.of(2020, 5, 15),
            "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
        );

        Attendance attendance = attendanceService.markAttendance(
            student.getStudentId(), LocalDate.now(), true, "On time"
        );

        assertNotNull(attendance);
        assertNotNull(attendance.getAttendanceId());
        assertTrue(attendance.getAttendanceId().startsWith("ATT-"));
        assertEquals(student.getStudentId(), attendance.getStudentId());
        assertTrue(attendance.isPresent());
    }

    @Test
    void testMarkAttendance_StudentNotFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            attendanceService.markAttendance(
                "NONEXISTENT", LocalDate.now(), true, ""
            );
        });
    }

    @Test
    void testGetAttendanceRate() {
        Student student = studentService.createStudent(
            "John", "Doe", LocalDate.of(2020, 5, 15),
            "Jane Doe", "123-456-7890", "123 Main St", "Preschool A"
        );

        attendanceService.markAttendance(student.getStudentId(), LocalDate.now(), true, "");
        attendanceService.markAttendance(student.getStudentId(), LocalDate.now().plusDays(1), true, "");
        attendanceService.markAttendance(student.getStudentId(), LocalDate.now().plusDays(2), false, "");

        double rate = attendanceService.getAttendanceRate(student.getStudentId());
        assertEquals(66.67, rate, 0.01);
    }
}

