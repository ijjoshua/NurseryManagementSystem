package org.example.model;

import java.util.Objects;

/**
 * Represents a course/subject in the nursery school.
 */
public class Course {
    private String courseId;
    private String courseName;
    private String description;
    private String className; // Which class this course belongs to
    private String teacherId; // Teacher assigned to teach this course

    public Course() {
    }

    public Course(String courseId, String courseName, String description, String className, String teacherId) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.className = className;
        this.teacherId = teacherId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return "Course{"
                + "courseId='" + courseId + '\''
                + ", courseName='" + courseName + '\''
                + ", description='" + description + '\''
                + ", className='" + className + '\''
                + ", teacherId='" + teacherId + '\''
                + '}';
    }
}

