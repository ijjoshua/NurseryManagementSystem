package org.example.repository;

import org.example.model.Attendance;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository for managing attendance data.
 */
public class AttendanceRepository {
    private final List<Attendance> attendances;
    private static AttendanceRepository instance;

    private AttendanceRepository() {
        this.attendances = new ArrayList<>();
    }

    /**
     * Singleton pattern implementation for AttendanceRepository.
     */
    public static synchronized AttendanceRepository getInstance() {
        if (instance == null) {
            instance = new AttendanceRepository();
        }
        return instance;
    }

    public void save(Attendance attendance) {
        attendances.removeIf(a -> a.getAttendanceId().equals(attendance.getAttendanceId()));
        attendances.add(attendance);
    }

    public Optional<Attendance> findById(String attendanceId) {
        return attendances.stream()
                .filter(a -> a.getAttendanceId().equals(attendanceId))
                .findFirst();
    }

    public List<Attendance> findAll() {
        return new ArrayList<>(attendances);
    }

    public List<Attendance> findByStudentId(String studentId) {
        return attendances.stream()
                .filter(a -> a.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Attendance> findByDate(LocalDate date) {
        return attendances.stream()
                .filter(a -> a.getDate().equals(date))
                .collect(Collectors.toList());
    }

    public List<Attendance> findByTeacherId(String teacherId) {
        return attendances.stream()
                .filter(a -> a.getTeacherId() != null && a.getTeacherId().equals(teacherId))
                .collect(Collectors.toList());
    }

    public List<Attendance> findStudentsByDate(LocalDate date) {
        return attendances.stream()
                .filter(a -> a.getDate().equals(date) && a.getStudentId() != null)
                .collect(Collectors.toList());
    }

    public List<Attendance> findTeachersByDate(LocalDate date) {
        return attendances.stream()
                .filter(a -> a.getDate().equals(date) && a.getTeacherId() != null)
                .collect(Collectors.toList());
    }

    public Attendance findByStudentAndDate(String studentId, LocalDate date) {
        return attendances.stream()
                .filter(a -> a.getStudentId() != null && a.getStudentId().equals(studentId) && a.getDate().equals(date))
                .findFirst()
                .orElse(null);
    }

    public Attendance findByTeacherAndDate(String teacherId, LocalDate date) {
        return attendances.stream()
                .filter(a -> a.getTeacherId() != null && a.getTeacherId().equals(teacherId) && a.getDate().equals(date))
                .findFirst()
                .orElse(null);
    }

    public boolean delete(String attendanceId) {
        return attendances.removeIf(a -> a.getAttendanceId().equals(attendanceId));
    }

    /**
     * Clears all attendance records. Used for testing purposes.
     */
    public void clear() {
        attendances.clear();
    }
}

