package org.example.service;

import org.example.model.ClassRoom;
import org.example.model.NurseryClass;
import org.example.model.Student;
import org.example.repository.ClassRoomRepository;
import org.example.repository.StudentRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for student management operations.
 * Implements business logic and validation.
 */
public class StudentService {
    private final StudentRepository studentRepository;
    private final ClassRoomRepository classRoomRepository;

    public StudentService() {
        this.studentRepository = StudentRepository.getInstance();
        this.classRoomRepository = ClassRoomRepository.getInstance();
    }

    public Student createStudent(String firstName, String lastName, LocalDate dateOfBirth,
                                  String parentName, String parentContact, String address,
                                  String className) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth cannot be empty");
        }

        // Validate age: Students below 2 years old and above 5 years old are not allowed
        int age = calculateAge(dateOfBirth);
        if (age < 2) {
            throw new IllegalArgumentException(
                "Student registration failed: Age is " + age + " years. " +
                "Only students between 2 and 5 years old are allowed to register in the nursery school."
            );
        }
        if (age > 5) {
            throw new IllegalArgumentException(
                "Student registration failed: Age is " + age + " years. " +
                "Only students between 2 and 5 years old are allowed to register in the nursery school."
            );
        }

        // Validate age appropriateness for the selected class
        ClassRoom classRoom = classRoomRepository.findByName(className)
                .orElseThrow(() -> new IllegalArgumentException("Class not found: " + className));
        
        if (classRoom instanceof NurseryClass) {
            NurseryClass nurseryClass = (NurseryClass) classRoom;
            if (!nurseryClass.isAgeAppropriate(age)) {
                throw new IllegalArgumentException(
                    "Student cannot join this class. Student age is " + age + " years, " +
                    "but " + nurseryClass.getClassType() + " is for ages " + 
                    nurseryClass.getMinAge() + "-" + nurseryClass.getMaxAge() + " years."
                );
            }
        }

        String studentId = "STU-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Student student = new Student(studentId, firstName, lastName, dateOfBirth,
                parentName, parentContact, address, className);
        studentRepository.save(student);
        
        // Update class enrollment
        classRoom.setCurrentEnrollment(classRoom.getCurrentEnrollment() + 1);
        classRoomRepository.save(classRoom);
        
        return student;
    }

    /**
     * Calculates the age in years from the date of birth.
     */
    private int calculateAge(LocalDate dateOfBirth) {
        LocalDate today = LocalDate.now();
        int age = today.getYear() - dateOfBirth.getYear();
        
        // Adjust if birthday hasn't occurred this year
        if (today.getMonthValue() < dateOfBirth.getMonthValue() ||
            (today.getMonthValue() == dateOfBirth.getMonthValue() && 
             today.getDayOfMonth() < dateOfBirth.getDayOfMonth())) {
            age--;
        }
        
        return age;
    }

    public Student updateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!studentRepository.exists(student.getStudentId())) {
            throw new IllegalArgumentException("Student not found");
        }
        if (student.getDateOfBirth() == null) {
            throw new IllegalArgumentException("Date of birth cannot be empty");
        }

        // Validate age: Students below 2 years old and above 5 years old are not allowed
        int age = calculateAge(student.getDateOfBirth());
        if (age < 2) {
            throw new IllegalArgumentException(
                "Student update failed: Age is " + age + " years. " +
                "Only students between 2 and 5 years old are allowed in the nursery school."
            );
        }
        if (age > 5) {
            throw new IllegalArgumentException(
                "Student update failed: Age is " + age + " years. " +
                "Only students between 2 and 5 years old are allowed in the nursery school."
            );
        }

        // Get old student to check if class changed
        Student oldStudent = studentRepository.findById(student.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        
        // If class changed, validate age appropriateness and update enrollments
        if (!oldStudent.getClassName().equals(student.getClassName())) {
            ClassRoom newClass = classRoomRepository.findByName(student.getClassName())
                    .orElseThrow(() -> new IllegalArgumentException("Class not found: " + student.getClassName()));
            
            if (newClass instanceof NurseryClass) {
                NurseryClass nurseryClass = (NurseryClass) newClass;
                if (!nurseryClass.isAgeAppropriate(age)) {
                    throw new IllegalArgumentException(
                        "Student cannot join this class. Student age is " + age + " years, " +
                        "but " + nurseryClass.getClassType() + " is for ages " + 
                        nurseryClass.getMinAge() + "-" + nurseryClass.getMaxAge() + " years."
                    );
                }
            }
            
            // Update enrollments
            ClassRoom oldClass = classRoomRepository.findByName(oldStudent.getClassName())
                    .orElse(null);
            if (oldClass != null) {
                oldClass.setCurrentEnrollment(Math.max(0, oldClass.getCurrentEnrollment() - 1));
                classRoomRepository.save(oldClass);
            }
            
            newClass.setCurrentEnrollment(newClass.getCurrentEnrollment() + 1);
            classRoomRepository.save(newClass);
        }

        studentRepository.save(student);
        return student;
    }

    public boolean deleteStudent(String studentId) {
        // Get student before deletion to update class enrollment
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null) {
            return false;
        }

        // Update class enrollment
        ClassRoom classRoom = classRoomRepository.findByName(student.getClassName()).orElse(null);
        if (classRoom != null) {
            classRoom.setCurrentEnrollment(Math.max(0, classRoom.getCurrentEnrollment() - 1));
            classRoomRepository.save(classRoom);
        }

        return studentRepository.delete(studentId);
    }

    public Student getStudentById(String studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getStudentsByClass(String className) {
        return studentRepository.findByClassName(className);
    }
}

