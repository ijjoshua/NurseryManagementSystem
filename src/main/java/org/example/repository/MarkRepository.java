package org.example.repository;

import org.example.model.Mark;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository for managing marks/grade data.
 */
public class MarkRepository {
    private final List<Mark> marks;
    private static MarkRepository instance;

    private MarkRepository() {
        this.marks = new ArrayList<>();
    }

    /**
     * Singleton pattern implementation for MarkRepository.
     */
    public static synchronized MarkRepository getInstance() {
        if (instance == null) {
            instance = new MarkRepository();
        }
        return instance;
    }

    public void save(Mark mark) {
        marks.removeIf(m -> m.getMarkId().equals(mark.getMarkId()));
        marks.add(mark);
    }

    public Optional<Mark> findById(String markId) {
        return marks.stream()
                .filter(m -> m.getMarkId().equals(markId))
                .findFirst();
    }

    public List<Mark> findAll() {
        return new ArrayList<>(marks);
    }

    public List<Mark> findByStudentId(String studentId) {
        return marks.stream()
                .filter(m -> m.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Mark> findByCourseId(String courseId) {
        return marks.stream()
                .filter(m -> m.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public List<Mark> findByStudentAndCourse(String studentId, String courseId) {
        return marks.stream()
                .filter(m -> m.getStudentId().equals(studentId) && m.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public boolean delete(String markId) {
        return marks.removeIf(m -> m.getMarkId().equals(markId));
    }

    public boolean exists(String markId) {
        return marks.stream().anyMatch(m -> m.getMarkId().equals(markId));
    }

    /**
     * Clears all marks. Used for testing purposes.
     */
    public void clear() {
        marks.clear();
    }
}

