package org.example.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents attendance records for students and teachers.
 */
public class Attendance {
    private String attendanceId;
    private String studentId;
    private String teacherId;
    private LocalDate date;
    private boolean present;
    private String notes;

    public Attendance() {
    }

    public Attendance(String attendanceId, String studentId, LocalDate date, boolean present, String notes) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.teacherId = null;
        this.date = date;
        this.present = present;
        this.notes = notes;
    }

    public Attendance(String attendanceId, String studentId, String teacherId, LocalDate date, boolean present, String notes) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.teacherId = teacherId;
        this.date = date;
        this.present = present;
        this.notes = notes;
    }

    public String getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(String attendanceId) {
        this.attendanceId = attendanceId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Attendance that = (Attendance) o;
        return Objects.equals(attendanceId, that.attendanceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attendanceId);
    }

    @Override
    public String toString() {
        return "Attendance{"
                + "attendanceId='" + attendanceId + '\''
                + ", studentId='" + studentId + '\''
                + ", date=" + date
                + ", present=" + present
                + ", notes='" + notes + '\''
                + '}';
    }
}

