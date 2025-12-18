package org.example.service;

import org.example.model.Course;
import org.example.repository.CourseRepository;
import org.example.repository.ClassRoomRepository;
import org.example.repository.TeacherRepository;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for course management operations.
 */
public class CourseService {
    private final CourseRepository courseRepository;
    private final ClassRoomRepository classRoomRepository;
    private final TeacherRepository teacherRepository;

    public CourseService() {
        this.courseRepository = CourseRepository.getInstance();
        this.classRoomRepository = ClassRoomRepository.getInstance();
        this.teacherRepository = TeacherRepository.getInstance();
    }

    public Course createCourse(String courseName, String description, String className, String teacherId) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        
        // Validate class exists
        if (!classRoomRepository.exists(className)) {
            throw new IllegalArgumentException("Class not found: " + className);
        }
        
        // Validate teacher if provided
        if (teacherId != null && !teacherId.isEmpty()) {
            if (!teacherRepository.exists(teacherId)) {
                throw new IllegalArgumentException("Teacher not found: " + teacherId);
            }
        }

        String courseId = "CRS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Course course = new Course(courseId, courseName, description, className, teacherId);
        courseRepository.save(course);
        return course;
    }

    public Course updateCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!courseRepository.exists(course.getCourseId())) {
            throw new IllegalArgumentException("Course not found");
        }
        courseRepository.save(course);
        return course;
    }

    public boolean deleteCourse(String courseId) {
        return courseRepository.delete(courseId);
    }

    public Course getCourseById(String courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseId));
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getCoursesByClass(String className) {
        return courseRepository.findByClassName(className);
    }

    public List<Course> getCoursesByTeacher(String teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }
}

