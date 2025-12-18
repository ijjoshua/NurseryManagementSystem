package org.example.service;

import org.example.model.Mark;
import org.example.repository.MarkRepository;
import org.example.repository.StudentRepository;
import org.example.repository.CourseRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for marks/grade management operations.
 */
public class MarkService {
    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public MarkService() {
        this.markRepository = MarkRepository.getInstance();
        this.studentRepository = StudentRepository.getInstance();
        this.courseRepository = CourseRepository.getInstance();
    }

    public Mark addMark(String studentId, String courseId, double score, 
                       LocalDate examDate, String examType, String remarks) {
        if (!studentRepository.exists(studentId)) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        if (!courseRepository.exists(courseId)) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        if (examDate == null) {
            throw new IllegalArgumentException("Exam date cannot be empty");
        }

        String markId = "MRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String grade = calculateGrade(score);
        Mark mark = new Mark(markId, studentId, courseId, score, grade, examDate, examType, remarks);
        markRepository.save(mark);
        return mark;
    }

    public Mark updateMark(Mark mark) {
        if (mark == null) {
            throw new IllegalArgumentException("Mark cannot be null");
        }
        if (!markRepository.exists(mark.getMarkId())) {
            throw new IllegalArgumentException("Mark not found");
        }
        // Recalculate grade if score changed
        mark.setGrade(calculateGrade(mark.getScore()));
        markRepository.save(mark);
        return mark;
    }

    public boolean deleteMark(String markId) {
        return markRepository.delete(markId);
    }

    public Mark getMarkById(String markId) {
        return markRepository.findById(markId)
                .orElseThrow(() -> new IllegalArgumentException("Mark not found: " + markId));
    }

    public List<Mark> getAllMarks() {
        return markRepository.findAll();
    }

    public List<Mark> getMarksByStudent(String studentId) {
        return markRepository.findByStudentId(studentId);
    }

    public List<Mark> getMarksByCourse(String courseId) {
        return markRepository.findByCourseId(courseId);
    }

    public List<Mark> getMarksByStudentAndCourse(String studentId, String courseId) {
        return markRepository.findByStudentAndCourse(studentId, courseId);
    }

    /**
     * Calculates letter grade based on score.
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

    /**
     * Calculates average score for a student across all courses.
     */
    public double calculateAverageScore(String studentId) {
        List<Mark> marks = markRepository.findByStudentId(studentId);
        if (marks.isEmpty()) {
            return 0.0;
        }
        double sum = marks.stream().mapToDouble(Mark::getScore).sum();
        return sum / marks.size();
    }

    /**
     * Generates marks report text for a student.
     */
    public String generateMarksReport(String studentId) {
        List<Mark> marks = markRepository.findByStudentId(studentId);
        if (marks.isEmpty()) {
            return "No marks found for this student.";
        }

        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("           STUDENT MARKS REPORT\n");
        report.append("═══════════════════════════════════════════════════════\n\n");
        
        // Get student info
        studentRepository.findById(studentId).ifPresent(student -> {
            report.append("Student ID: ").append(student.getStudentId()).append("\n");
            report.append("Student Name: ").append(student.getFullName()).append("\n");
            report.append("Class: ").append(student.getClassName()).append("\n\n");
        });
        
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("COURSE MARKS DETAILS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");
        
        // Group marks by course
        marks.stream()
            .collect(java.util.stream.Collectors.groupingBy(Mark::getCourseId))
            .forEach((courseId, courseMarks) -> {
                courseRepository.findById(courseId).ifPresent(course -> {
                    report.append("Course: ").append(course.getCourseName()).append("\n");
                    report.append("─────────────────────────────────────────────────────\n");
                    
                    double courseAverage = courseMarks.stream()
                        .mapToDouble(Mark::getScore)
                        .average()
                        .orElse(0.0);
                    
                    courseMarks.forEach(mark -> {
                        report.append(String.format("  %s - Score: %.2f%% | Grade: %s | Date: %s\n",
                            mark.getExamType() != null ? mark.getExamType() : "Exam",
                            mark.getScore(),
                            mark.getGrade(),
                            mark.getExamDate().toString()));
                        if (mark.getRemarks() != null && !mark.getRemarks().isEmpty()) {
                            report.append("    Remarks: ").append(mark.getRemarks()).append("\n");
                        }
                    });
                    
                    report.append(String.format("  Course Average: %.2f%% | Grade: %s\n\n",
                        courseAverage,
                        calculateGrade(courseAverage)));
                });
            });
        
        double overallAverage = calculateAverageScore(studentId);
        report.append("═══════════════════════════════════════════════════════\n");
        report.append(String.format("OVERALL AVERAGE: %.2f%% | Grade: %s\n", overallAverage, calculateGrade(overallAverage)));
        report.append("═══════════════════════════════════════════════════════\n");
        
        return report.toString();
    }
}

