package org.example.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a mark/grade for a student in a course.
 */
public class Mark {
    private String markId;
    private String studentId;
    private String courseId;
    private double score; // Mark out of 100
    private String grade; // Letter grade (A, B, C, D, F)
    private LocalDate examDate;
    private String examType; // e.g., "Quiz", "Midterm", "Final", "Assignment"
    private String remarks;

    public Mark() {
    }

    public Mark(String markId, String studentId, String courseId, double score, 
                String grade, LocalDate examDate, String examType, String remarks) {
        this.markId = markId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.score = score;
        this.grade = grade;
        this.examDate = examDate;
        this.examType = examType;
        this.remarks = remarks;
    }

    public String getMarkId() {
        return markId;
    }

    public void setMarkId(String markId) {
        this.markId = markId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
        // Auto-calculate grade when score is set
        this.grade = calculateGrade(score);
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public String getExamType() {
        return examType;
    }

    public void setExamType(String examType) {
        this.examType = examType;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    /**
     * Calculates letter grade based on score.
     * @param score the numerical score
     * @return letter grade (A, B, C, D, F)
     */
    private String calculateGrade(double score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Mark mark = (Mark) o;
        return Objects.equals(markId, mark.markId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(markId);
    }

    @Override
    public String toString() {
        return "Mark{"
                + "markId='" + markId + '\''
                + ", studentId='" + studentId + '\''
                + ", courseId='" + courseId + '\''
                + ", score=" + score
                + ", grade='" + grade + '\''
                + ", examDate=" + examDate
                + ", examType='" + examType + '\''
                + ", remarks='" + remarks + '\''
                + '}';
    }
}

