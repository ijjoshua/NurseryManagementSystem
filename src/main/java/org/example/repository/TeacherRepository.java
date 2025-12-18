package org.example.repository;

import org.example.model.Teacher;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository for managing teacher data.
 */
public class TeacherRepository {
    private final List<Teacher> teachers;
    private static TeacherRepository instance;

    private TeacherRepository() {
        this.teachers = new ArrayList<>();
        initializeSampleData();
    }

    /**
     * Singleton pattern implementation for TeacherRepository.
     */
    public static synchronized TeacherRepository getInstance() {
        if (instance == null) {
            instance = new TeacherRepository();
        }
        return instance;
    }

    public void save(Teacher teacher) {
        teachers.removeIf(t -> t.getTeacherId().equals(teacher.getTeacherId()));
        teachers.add(teacher);
    }

    public Optional<Teacher> findById(String teacherId) {
        return teachers.stream()
                .filter(t -> t.getTeacherId().equals(teacherId))
                .findFirst();
    }

    public List<Teacher> findAll() {
        return new ArrayList<>(teachers);
    }

    public List<Teacher> findByClassName(String className) {
        return teachers.stream()
                .filter(t -> t.getClassName().equals(className))
                .collect(Collectors.toList());
    }

    public boolean delete(String teacherId) {
        return teachers.removeIf(t -> t.getTeacherId().equals(teacherId));
    }

    public boolean exists(String teacherId) {
        return teachers.stream().anyMatch(t -> t.getTeacherId().equals(teacherId));
    }

    /**
     * Clears all teachers. Used for testing purposes.
     */
    public void clear() {
        teachers.clear();
    }

    private void initializeSampleData() {
        // Sample data for demonstration
    }
}

