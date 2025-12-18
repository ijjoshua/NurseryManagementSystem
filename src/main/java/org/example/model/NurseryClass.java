package org.example.model;

import java.util.Objects;

/**
 * Abstract base class for nursery school classes.
 * Defines common structure and behavior for all class types.
 */
public abstract class NurseryClass extends ClassRoom {
    private int minAge;
    private int maxAge;
    private String description;
    private boolean requiresAssessments;

    public NurseryClass() {
        super();
    }

    public NurseryClass(String className, String teacherId, int capacity, int currentEnrollment, 
                       String ageGroup, int minAge, int maxAge, String description, boolean requiresAssessments) {
        super(className, teacherId, capacity, currentEnrollment, ageGroup);
        this.minAge = minAge;
        this.maxAge = maxAge;
        this.description = description;
        this.requiresAssessments = requiresAssessments;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public int getMaxAge() {
        return maxAge;
    }

    public void setMaxAge(int maxAge) {
        this.maxAge = maxAge;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean requiresAssessments() {
        return requiresAssessments;
    }

    public void setRequiresAssessments(boolean requiresAssessments) {
        this.requiresAssessments = requiresAssessments;
    }

    /**
     * Validates if a student's age is appropriate for this class.
     * @param studentAge the age of the student
     * @return true if the age is within the acceptable range
     */
    public boolean isAgeAppropriate(int studentAge) {
        return studentAge >= minAge && studentAge <= maxAge;
    }

    /**
     * Validates if a teacher can be assigned to this class.
     * @param teacher the teacher to validate
     * @return true if the teacher can be assigned
     */
    public abstract boolean canAssignTeacher(Teacher teacher);

    /**
     * Gets the class type name.
     * @return the type of class (e.g., "Baby Class", "Middle Class", "Top Class")
     */
    public abstract String getClassType();

    @Override
    public String toString() {
        return getClassType() + "{" + super.toString() + 
               ", minAge=" + minAge + 
               ", maxAge=" + maxAge + 
               ", description='" + description + '\'' +
               ", requiresAssessments=" + requiresAssessments + '}';
    }
}

