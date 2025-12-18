package org.example.service;

import org.example.model.BabyClass;
import org.example.model.ClassRoom;
import org.example.model.MiddleClass;
import org.example.model.NurseryClass;
import org.example.model.Teacher;
import org.example.model.TopClass;
import org.example.repository.ClassRoomRepository;
import org.example.repository.TeacherRepository;
import java.util.List;

/**
 * Service layer for classroom management operations.
 */
public class ClassRoomService {
    private final ClassRoomRepository classRoomRepository;
    private final TeacherRepository teacherRepository;

    public ClassRoomService() {
        this.classRoomRepository = ClassRoomRepository.getInstance();
        this.teacherRepository = TeacherRepository.getInstance();
    }

    public ClassRoom createClassRoom(String className, String teacherId, int capacity, String ageGroup) {
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        if (classRoomRepository.exists(className)) {
            throw new IllegalArgumentException("Class already exists: " + className);
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }

        ClassRoom classRoom = new ClassRoom(className, teacherId, capacity, 0, ageGroup);
        classRoomRepository.save(classRoom);
        return classRoom;
    }

    /**
     * Creates a BabyClass (ages 2-3, max 15 students, requires Early Childhood Educator).
     */
    public NurseryClass createBabyClass(String className, String teacherId) {
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        if (classRoomRepository.exists(className)) {
            throw new IllegalArgumentException("Class already exists: " + className);
        }

        // Validate teacher if provided
        if (teacherId != null && !teacherId.isEmpty()) {
            Teacher teacher = teacherRepository.findById(teacherId)
                    .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));
            BabyClass babyClass = new BabyClass();
            if (!babyClass.canAssignTeacher(teacher)) {
                throw new IllegalArgumentException(
                    "BabyClass requires a teacher with specialization 'Early Childhood Educator'. " +
                    "Selected teacher has specialization: " + 
                    (teacher.getSpecialization() != null ? teacher.getSpecialization() : "None"));
            }
        }

        BabyClass babyClass = new BabyClass(className, teacherId, 0);
        classRoomRepository.save(babyClass);
        return babyClass;
    }

    /**
     * Creates a MiddleClass (ages 3-4, max 20 students).
     */
    public NurseryClass createMiddleClass(String className, String teacherId) {
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        if (classRoomRepository.exists(className)) {
            throw new IllegalArgumentException("Class already exists: " + className);
        }

        MiddleClass middleClass = new MiddleClass(className, teacherId, 0);
        classRoomRepository.save(middleClass);
        return middleClass;
    }

    /**
     * Creates a TopClass (ages 4-5, max 25 students, requires assessments).
     */
    public NurseryClass createTopClass(String className, String teacherId) {
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        if (classRoomRepository.exists(className)) {
            throw new IllegalArgumentException("Class already exists: " + className);
        }

        TopClass topClass = new TopClass(className, teacherId, 0);
        classRoomRepository.save(topClass);
        return topClass;
    }

    public ClassRoom updateClassRoom(ClassRoom classRoom) {
        if (classRoom == null) {
            throw new IllegalArgumentException("ClassRoom cannot be null");
        }
        classRoomRepository.save(classRoom);
        return classRoom;
    }

    public boolean deleteClassRoom(String className) {
        return classRoomRepository.delete(className);
    }

    public ClassRoom getClassRoomByName(String className) {
        return classRoomRepository.findByName(className)
                .orElseThrow(() -> new IllegalArgumentException("ClassRoom not found: " + className));
    }

    public List<ClassRoom> getAllClassRooms() {
        return classRoomRepository.findAll();
    }
}

