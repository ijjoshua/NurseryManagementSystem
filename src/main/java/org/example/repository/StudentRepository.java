package org.example.repository;

import org.example.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository for managing student data.
 * Implements Repository pattern for data access abstraction.
 */
public class StudentRepository {
    private final List<Student> students;
    private static StudentRepository instance;

    private StudentRepository() {
        this.students = new ArrayList<>();
        initializeSampleData();
    }

    /**
     * Singleton pattern implementation for StudentRepository.
     */
    public static synchronized StudentRepository getInstance() {
        if (instance == null) {
            instance = new StudentRepository();
        }
        return instance;
    }

    public void save(Student student) {
        students.removeIf(s -> s.getStudentId().equals(student.getStudentId()));
        students.add(student);
    }

    public Optional<Student> findById(String studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public List<Student> findByClassName(String className) {
        return students.stream()
                .filter(s -> s.getClassName().equals(className))
                .collect(Collectors.toList());
    }

    public boolean delete(String studentId) {
        return students.removeIf(s -> s.getStudentId().equals(studentId));
    }

    public boolean exists(String studentId) {
        return students.stream().anyMatch(s -> s.getStudentId().equals(studentId));
    }

    /**
     * Clears all students. Used for testing purposes.
     */
    public void clear() {
        students.clear();
    }

    private void initializeSampleData() {
        // Sample data for demonstration
    }
}

