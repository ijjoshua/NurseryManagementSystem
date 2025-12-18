package org.example.model;

/**
 * TopClass for ages 4-5.
 * Prepares students for primary school: basic reading, writing, and arithmetic.
 * Must include assessments every term.
 * Capacity: 25 students.
 */
public class TopClass extends NurseryClass {
    private static final int MAX_CAPACITY = 25;
    private static final int MIN_AGE = 4;
    private static final int MAX_AGE = 5;

    public TopClass() {
        super();
        setMinAge(MIN_AGE);
        setMaxAge(MAX_AGE);
        setDescription("Prepares students for primary school: basic reading, writing, and arithmetic");
        setRequiresAssessments(true);
    }

    public TopClass(String className, String teacherId, int currentEnrollment) {
        super(className, teacherId, MAX_CAPACITY, currentEnrollment,
              MIN_AGE + "-" + MAX_AGE + " years", MIN_AGE, MAX_AGE,
              "Prepares students for primary school: basic reading, writing, and arithmetic", true);
    }

    @Override
    public boolean canAssignTeacher(Teacher teacher) {
        // TopClass can accept any teacher
        return teacher != null;
    }

    @Override
    public String getClassType() {
        return "Top Class";
    }

    @Override
    public void setCapacity(int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException(
                "TopClass capacity cannot exceed " + MAX_CAPACITY + " students");
        }
        super.setCapacity(capacity);
    }
}

