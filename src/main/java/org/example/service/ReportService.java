package org.example.service;

import org.example.model.Attendance;
import org.example.model.ClassRoom;
import org.example.model.Student;
import org.example.model.Teacher;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Service for generating reports in various formats.
 */
public class ReportService {
    private final StudentService studentService;
    private final TeacherService teacherService;
    private final AttendanceService attendanceService;
    private final ClassRoomService classRoomService;
    
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_ONLY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ReportService() {
        this.studentService = new StudentService();
        this.teacherService = new TeacherService();
        this.attendanceService = new AttendanceService();
        this.classRoomService = new ClassRoomService();
    }

    /**
     * Generates a comprehensive student report.
     */
    public String generateStudentReport() {
        List<Student> students = studentService.getAllStudents();
        StringBuilder report = new StringBuilder();
        
        report.append("=".repeat(80)).append("\n");
        report.append("STUDENT REPORT\n");
        report.append("Generated on: ").append(java.time.LocalDateTime.now().format(DATE_TIME_FORMATTER)).append("\n");
        report.append("=".repeat(80)).append("\n\n");
        
        report.append(String.format("%-15s %-20s %-20s %-15s %-20s\n", 
            "Student ID", "Name", "Date of Birth", "Class", "Parent Name"));
        report.append("-".repeat(80)).append("\n");
        
        for (Student student : students) {
            report.append(String.format("%-15s %-20s %-20s %-15s %-20s\n",
                student.getStudentId(),
                student.getFirstName() + " " + student.getLastName(),
                student.getDateOfBirth() != null ? student.getDateOfBirth().format(DATE_ONLY_FORMATTER) : "N/A",
                student.getClassName(),
                student.getParentName() != null ? student.getParentName() : "N/A"
            ));
        }
        
        report.append("\n").append("-".repeat(80)).append("\n");
        report.append("Total Students: ").append(students.size()).append("\n");
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generates a comprehensive teacher report.
     */
    public String generateTeacherReport() {
        List<Teacher> teachers = teacherService.getAllTeachers();
        StringBuilder report = new StringBuilder();
        
        report.append("=".repeat(80)).append("\n");
        report.append("TEACHER REPORT\n");
        report.append("Generated on: ").append(java.time.LocalDateTime.now().format(DATE_TIME_FORMATTER)).append("\n");
        report.append("=".repeat(80)).append("\n\n");
        
        report.append(String.format("%-15s %-20s %-30s %-15s %-20s\n", 
            "Teacher ID", "Name", "Email", "Phone", "Class"));
        report.append("-".repeat(80)).append("\n");
        
        for (Teacher teacher : teachers) {
            report.append(String.format("%-15s %-20s %-30s %-15s %-20s\n",
                teacher.getTeacherId(),
                teacher.getFirstName() + " " + teacher.getLastName(),
                teacher.getEmail(),
                teacher.getPhoneNumber() != null ? teacher.getPhoneNumber() : "N/A",
                teacher.getClassName() != null ? teacher.getClassName() : "N/A"
            ));
        }
        
        report.append("\n").append("-".repeat(80)).append("\n");
        report.append("Total Teachers: ").append(teachers.size()).append("\n");
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generates an attendance report.
     */
    public String generateAttendanceReport(LocalDate startDate, LocalDate endDate) {
        List<Attendance> allAttendance = attendanceService.getAllAttendance();
        StringBuilder report = new StringBuilder();
        
        report.append("=".repeat(80)).append("\n");
        report.append("ATTENDANCE REPORT\n");
        report.append("Period: ").append(startDate.format(DATE_ONLY_FORMATTER))
               .append(" to ").append(endDate.format(DATE_ONLY_FORMATTER)).append("\n");
        report.append("Generated on: ").append(java.time.LocalDateTime.now().format(DATE_TIME_FORMATTER)).append("\n");
        report.append("=".repeat(80)).append("\n\n");
        
        // Filter attendance by date range
        List<Attendance> filteredAttendance = allAttendance.stream()
            .filter(a -> !a.getDate().isBefore(startDate) && !a.getDate().isAfter(endDate))
            .toList();
        
        report.append(String.format("%-15s %-15s %-15s %-30s\n", 
            "Student ID", "Date", "Status", "Notes"));
        report.append("-".repeat(80)).append("\n");
        
        long presentCount = 0;
        long absentCount = 0;
        
        for (Attendance attendance : filteredAttendance) {
            String status = attendance.isPresent() ? "Present" : "Absent";
            if (attendance.isPresent()) {
                presentCount++;
            } else {
                absentCount++;
            }
            
            report.append(String.format("%-15s %-15s %-15s %-30s\n",
                attendance.getStudentId(),
                attendance.getDate().format(DATE_ONLY_FORMATTER),
                status,
                attendance.getNotes() != null ? attendance.getNotes() : ""
            ));
        }
        
        report.append("\n").append("-".repeat(80)).append("\n");
        report.append("Total Records: ").append(filteredAttendance.size()).append("\n");
        report.append("Present: ").append(presentCount).append("\n");
        report.append("Absent: ").append(absentCount).append("\n");
        if (filteredAttendance.size() > 0) {
            double attendanceRate = (double) presentCount / filteredAttendance.size() * 100;
            report.append("Attendance Rate: ").append(String.format("%.2f", attendanceRate)).append("%\n");
        }
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generates a class report.
     */
    public String generateClassReport() {
        List<ClassRoom> classes = classRoomService.getAllClassRooms();
        StringBuilder report = new StringBuilder();
        
        report.append("=".repeat(80)).append("\n");
        report.append("CLASS REPORT\n");
        report.append("Generated on: ").append(java.time.LocalDateTime.now().format(DATE_TIME_FORMATTER)).append("\n");
        report.append("=".repeat(80)).append("\n\n");
        
        report.append(String.format("%-20s %-20s %-15s %-15s %-15s\n", 
            "Class Name", "Age Group", "Capacity", "Enrollment", "Available"));
        report.append("-".repeat(80)).append("\n");
        
        for (ClassRoom classRoom : classes) {
            int available = classRoom.getCapacity() - classRoom.getCurrentEnrollment();
            report.append(String.format("%-20s %-20s %-15s %-15s %-15s\n",
                classRoom.getClassName(),
                classRoom.getAgeGroup(),
                String.valueOf(classRoom.getCapacity()),
                String.valueOf(classRoom.getCurrentEnrollment()),
                String.valueOf(available)
            ));
        }
        
        report.append("\n").append("-".repeat(80)).append("\n");
        report.append("Total Classes: ").append(classes.size()).append("\n");
        int totalCapacity = classes.stream().mapToInt(ClassRoom::getCapacity).sum();
        int totalEnrollment = classes.stream().mapToInt(ClassRoom::getCurrentEnrollment).sum();
        report.append("Total Capacity: ").append(totalCapacity).append("\n");
        report.append("Total Enrollment: ").append(totalEnrollment).append("\n");
        report.append("Total Available: ").append(totalCapacity - totalEnrollment).append("\n");
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Saves a report to a text file.
     */
    public boolean saveReportToFile(String reportContent, String fileName) {
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(reportContent);
            writer.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

