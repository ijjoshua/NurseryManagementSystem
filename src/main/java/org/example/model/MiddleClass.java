package org.example.model;

/**
 * MiddleClass for ages 3-4.
 * Focus on language development, basic counting, and storytelling.
 * Capacity: 20 students.
 */
public class MiddleClass extends NurseryClass {
    private static final int MAX_CAPACITY = 20;
    private static final int MIN_AGE = 3;
    private static final int MAX_AGE = 4;

    public MiddleClass() {
        super();
        setMinAge(MIN_AGE);
        setMaxAge(MAX_AGE);
        setDescription("Focus on language development, basic counting, and storytelling");
        setRequiresAssessments(false);
    }

    public MiddleClass(String className, String teacherId, int currentEnrollment) {
        super(className, teacherId, MAX_CAPACITY, currentEnrollment,
              MIN_AGE + "-" + MAX_AGE + " years", MIN_AGE, MAX_AGE,
              "Focus on language development, basic counting, and storytelling", false);
    }

    @Override
    public boolean canAssignTeacher(Teacher teacher) {
        // MiddleClass can accept any teacher
        return teacher != null;
    }

    @Override
    public String getClassType() {
        return "Middle Class";
    }

    @Override
    public void setCapacity(int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException(
                "MiddleClass capacity cannot exceed " + MAX_CAPACITY + " students");
        }
        super.setCapacity(capacity);
    }
}

