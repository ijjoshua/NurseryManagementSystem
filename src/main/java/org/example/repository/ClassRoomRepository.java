package org.example.repository;

import org.example.model.ClassRoom;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing classroom data.
 */
public class ClassRoomRepository {
    private final List<ClassRoom> classRooms;
    private static ClassRoomRepository instance;

    private ClassRoomRepository() {
        this.classRooms = new ArrayList<>();
        initializeSampleData();
    }

    /**
     * Singleton pattern implementation for ClassRoomRepository.
     */
    public static synchronized ClassRoomRepository getInstance() {
        if (instance == null) {
            instance = new ClassRoomRepository();
        }
        return instance;
    }

    public void save(ClassRoom classRoom) {
        classRooms.removeIf(c -> c.getClassName().equals(classRoom.getClassName()));
        classRooms.add(classRoom);
    }

    public Optional<ClassRoom> findByName(String className) {
        return classRooms.stream()
                .filter(c -> c.getClassName().equals(className))
                .findFirst();
    }

    public List<ClassRoom> findAll() {
        return new ArrayList<>(classRooms);
    }

    public boolean delete(String className) {
        return classRooms.removeIf(c -> c.getClassName().equals(className));
    }

    public boolean exists(String className) {
        return classRooms.stream().anyMatch(c -> c.getClassName().equals(className));
    }

    /**
     * Clears all classrooms. Used for testing purposes.
     */
    public void clear() {
        classRooms.clear();
    }

    private void initializeSampleData() {
        // Sample data for demonstration
        classRooms.add(new ClassRoom("Toddlers", null, 15, 0, "2-3 years"));
        classRooms.add(new ClassRoom("Preschool A", null, 20, 0, "3-4 years"));
        classRooms.add(new ClassRoom("Preschool B", null, 20, 0, "4-5 years"));
    }
}

