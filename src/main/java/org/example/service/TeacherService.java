package org.example.service;

import org.example.model.Teacher;
import org.example.repository.TeacherRepository;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for teacher management operations.
 */
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService() {
        this.teacherRepository = TeacherRepository.getInstance();
    }

    public Teacher createTeacher(String firstName, String lastName, String email,
                                  String phoneNumber, String specialization, String className) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        String teacherId = "TCH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Teacher teacher = new Teacher(teacherId, firstName, lastName, email,
                phoneNumber, specialization, className);
        teacherRepository.save(teacher);
        return teacher;
    }

    public Teacher updateTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher cannot be null");
        }
        if (!teacherRepository.exists(teacher.getTeacherId())) {
            throw new IllegalArgumentException("Teacher not found");
        }
        teacherRepository.save(teacher);
        return teacher;
    }

    public boolean deleteTeacher(String teacherId) {
        return teacherRepository.delete(teacherId);
    }

    public Teacher getTeacherById(String teacherId) {
        return teacherRepository.findById(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public List<Teacher> getTeachersByClass(String className) {
        return teacherRepository.findByClassName(className);
    }
}

