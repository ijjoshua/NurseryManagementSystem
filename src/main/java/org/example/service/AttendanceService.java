package org.example.service;

import org.example.model.Attendance;
import org.example.repository.AttendanceRepository;
import org.example.repository.StudentRepository;
import org.example.repository.TeacherRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for attendance management operations.
 */
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public AttendanceService() {
        this.attendanceRepository = AttendanceRepository.getInstance();
        this.studentRepository = StudentRepository.getInstance();
        this.teacherRepository = TeacherRepository.getInstance();
    }

    public Attendance markAttendance(String studentId, LocalDate date, boolean present, String notes) {
        if (!studentRepository.exists(studentId)) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }

        // Check if attendance already exists for this student and date
        Attendance existing = attendanceRepository.findByStudentAndDate(studentId, date);
        if (existing != null) {
            existing.setPresent(present);
            existing.setNotes(notes);
            attendanceRepository.save(existing);
            return existing;
        }

        String attendanceId = "ATT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Attendance attendance = new Attendance(attendanceId, studentId, date, present, notes);
        attendanceRepository.save(attendance);
        return attendance;
    }

    public List<Attendance> getAttendanceByStudent(String studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public Attendance markTeacherAttendance(String teacherId, LocalDate date, boolean present, String notes) {
        if (!teacherRepository.exists(teacherId)) {
            throw new IllegalArgumentException("Teacher not found: " + teacherId);
        }

        // Check if attendance already exists for this teacher and date
        Attendance existing = attendanceRepository.findByTeacherAndDate(teacherId, date);
        if (existing != null) {
            existing.setPresent(present);
            existing.setNotes(notes);
            attendanceRepository.save(existing);
            return existing;
        }

        String attendanceId = "ATT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Attendance attendance = new Attendance(attendanceId, null, teacherId, date, present, notes);
        attendanceRepository.save(attendance);
        return attendance;
    }

    public List<Attendance> getAttendanceByTeacher(String teacherId) {
        return attendanceRepository.findByTeacherId(teacherId);
    }

    public List<Attendance> getStudentAttendanceByDate(LocalDate date) {
        return attendanceRepository.findStudentsByDate(date);
    }

    public List<Attendance> getTeacherAttendanceByDate(LocalDate date) {
        return attendanceRepository.findTeachersByDate(date);
    }

    public double getAttendanceRate(String studentId) {
        List<Attendance> attendances = attendanceRepository.findByStudentId(studentId);
        if (attendances.isEmpty()) {
            return 0.0;
        }
        long presentCount = attendances.stream().filter(Attendance::isPresent).count();
        return (double) presentCount / attendances.size() * 100;
    }
}

