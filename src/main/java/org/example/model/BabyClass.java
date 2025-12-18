package org.example.model;

/**
 * BabyClass for ages 2-3.
 * Focused on motor skills, play-based learning.
 * Must not exceed 15 students.
 * Only teachers with role "Early Childhood Educator" can be assigned.
 */
public class BabyClass extends NurseryClass {
    private static final int MAX_CAPACITY = 15;
    private static final int MIN_AGE = 2;
    private static final int MAX_AGE = 3;
    private static final String REQUIRED_SPECIALIZATION = "Early Childhood Educator";

    public BabyClass() {
        super();
        setMinAge(MIN_AGE);
        setMaxAge(MAX_AGE);
        setDescription("Focused on motor skills, play-based learning");
        setRequiresAssessments(false);
    }

    public BabyClass(String className, String teacherId, int currentEnrollment) {
        super(className, teacherId, MAX_CAPACITY, currentEnrollment, 
              MIN_AGE + "-" + MAX_AGE + " years", MIN_AGE, MAX_AGE,
              "Focused on motor skills, play-based learning", false);
    }

    @Override
    public boolean canAssignTeacher(Teacher teacher) {
        if (teacher == null) {
            return false;
        }
        // BabyClass requires "Early Childhood Educator" specialization
        return REQUIRED_SPECIALIZATION.equalsIgnoreCase(teacher.getSpecialization());
    }

    @Override
    public String getClassType() {
        return "Baby Class";
    }

    @Override
    public void setCapacity(int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException(
                "BabyClass capacity cannot exceed " + MAX_CAPACITY + " students");
        }
        super.setCapacity(capacity);
    }
}

