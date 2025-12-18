package org.example.repository;

import org.example.model.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository for managing course data.
 */
public class CourseRepository {
    private final List<Course> courses;
    private static CourseRepository instance;

    private CourseRepository() {
        this.courses = new ArrayList<>();
    }

    /**
     * Singleton pattern implementation for CourseRepository.
     */
    public static synchronized CourseRepository getInstance() {
        if (instance == null) {
            instance = new CourseRepository();
        }
        return instance;
    }

    public void save(Course course) {
        courses.removeIf(c -> c.getCourseId().equals(course.getCourseId()));
        courses.add(course);
    }

    public Optional<Course> findById(String courseId) {
        return courses.stream()
                .filter(c -> c.getCourseId().equals(courseId))
                .findFirst();
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public List<Course> findByClassName(String className) {
        return courses.stream()
                .filter(c -> c.getClassName().equals(className))
                .collect(Collectors.toList());
    }

    public List<Course> findByTeacherId(String teacherId) {
        return courses.stream()
                .filter(c -> c.getTeacherId() != null && c.getTeacherId().equals(teacherId))
                .collect(Collectors.toList());
    }

    public boolean delete(String courseId) {
        return courses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    public boolean exists(String courseId) {
        return courses.stream().anyMatch(c -> c.getCourseId().equals(courseId));
    }

    /**
     * Clears all courses. Used for testing purposes.
     */
    public void clear() {
        courses.clear();
    }
}

