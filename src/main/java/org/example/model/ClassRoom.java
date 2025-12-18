package org.example.model;

import java.util.Objects;

/**
 * Represents a classroom in the nursery school.
 */
public class ClassRoom {
    private String className;
    private String teacherId;
    private int capacity;
    private int currentEnrollment;
    private String ageGroup;

    public ClassRoom() {
    }

    public ClassRoom(String className, String teacherId, int capacity, int currentEnrollment, String ageGroup) {
        this.className = className;
        this.teacherId = teacherId;
        this.capacity = capacity;
        this.currentEnrollment = currentEnrollment;
        this.ageGroup = ageGroup;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getCurrentEnrollment() {
        return currentEnrollment;
    }

    public void setCurrentEnrollment(int currentEnrollment) {
        this.currentEnrollment = currentEnrollment;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public boolean hasSpace() {
        return currentEnrollment < capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ClassRoom classRoom = (ClassRoom) o;
        return Objects.equals(className, classRoom.className);
    }

    @Override
    public int hashCode() {
        return Objects.hash(className);
    }

    @Override
    public String toString() {
        return "ClassRoom{"
                + "className='" + className + '\''
                + ", teacherId='" + teacherId + '\''
                + ", capacity=" + capacity
                + ", currentEnrollment=" + currentEnrollment
                + ", ageGroup='" + ageGroup + '\''
                + '}';
    }
}

