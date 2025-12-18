package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import org.example.service.AttendanceService;
import org.example.service.ClassRoomService;
import org.example.service.ReportService;
import org.example.service.StudentService;
import org.example.service.TeacherService;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Controller for dashboard view.
 */
public class DashboardController {
    @FXML
    private Label totalStudentsLabel;

    @FXML
    private Label totalTeachersLabel;

    @FXML
    private Label totalClassesLabel;

    @FXML
    private Label totalAttendanceLabel;

    @FXML
    private Button studentReportButton;

    @FXML
    private Button teacherReportButton;

    @FXML
    private Button attendanceReportButton;

    @FXML
    private Button classReportButton;

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final ClassRoomService classRoomService;
    private final AttendanceService attendanceService;
    private final ReportService reportService;

    public DashboardController() {
        this.studentService = new StudentService();
        this.teacherService = new TeacherService();
        this.classRoomService = new ClassRoomService();
        this.attendanceService = new AttendanceService();
        this.reportService = new ReportService();
    }

    @FXML
    public void initialize() {
        updateStatistics();
    }

    private void updateStatistics() {
        totalStudentsLabel.setText(String.valueOf(studentService.getAllStudents().size()));
        totalTeachersLabel.setText(String.valueOf(teacherService.getAllTeachers().size()));
        totalClassesLabel.setText(String.valueOf(classRoomService.getAllClassRooms().size()));
        totalAttendanceLabel.setText(String.valueOf(attendanceService.getAllAttendance().size()));
    }

    @FXML
    private void generateStudentReport() {
        try {
            String report = reportService.generateStudentReport();
            showReportDialog(report, "Student Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate student report: " + e.getMessage());
        }
    }

    @FXML
    private void generateTeacherReport() {
        try {
            String report = reportService.generateTeacherReport();
            showReportDialog(report, "Teacher Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate teacher report: " + e.getMessage());
        }
    }

    @FXML
    private void generateAttendanceReport() {
        try {
            // Use last 30 days as default
            LocalDate endDate = LocalDate.now();
            LocalDate startDate = LocalDate.now().minusDays(30);
            String report = reportService.generateAttendanceReport(startDate, endDate);
            showReportDialog(report, "Attendance Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate attendance report: " + e.getMessage());
        }
    }

    @FXML
    private void generateClassReport() {
        try {
            String report = reportService.generateClassReport();
            showReportDialog(report, "Class Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate class report: " + e.getMessage());
        }
    }

    private void showReportDialog(String report, String title) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(title + " Generated Successfully");
        alert.setContentText("Report has been generated. Would you like to:\n\n" +
                "1. View in Reports section (more options)\n" +
                "2. Save to file now");
        
        // Create custom buttons
        javafx.scene.control.ButtonType viewReportsButton = new javafx.scene.control.ButtonType("View in Reports");
        javafx.scene.control.ButtonType saveNowButton = new javafx.scene.control.ButtonType("Save to File");
        javafx.scene.control.ButtonType cancelButton = new javafx.scene.control.ButtonType("Cancel", 
                javafx.scene.control.ButtonBar.ButtonData.CANCEL_CLOSE);
        
        alert.getButtonTypes().setAll(viewReportsButton, saveNowButton, cancelButton);
        
        alert.showAndWait().ifPresent(response -> {
            if (response == viewReportsButton) {
                // Navigate to reports view
                navigateToReports();
            } else if (response == saveNowButton) {
                // Save to file
                saveReportToFile(report, title.replace(" ", "_"));
            }
        });
    }

    private void navigateToReports() {
        // Simple approach: show message to use Reports button
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Navigate to Reports");
        alert.setHeaderText("Go to Reports Section");
        alert.setContentText("Please click the '📄 Reports' button in the navigation bar above to view and manage all reports with more options.");
        alert.showAndWait();
    }

    private void saveReportToFile(String reportContent, String defaultFileName) {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Save Report");
        fileChooser.setInitialFileName(defaultFileName + "_" + LocalDate.now() + ".txt");
        fileChooser.getExtensionFilters().add(
            new javafx.stage.FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        javafx.stage.Stage stage = (javafx.stage.Stage) studentReportButton.getScene().getWindow();
        java.io.File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            if (reportService.saveReportToFile(reportContent, file.getAbsolutePath())) {
                showAlert(Alert.AlertType.INFORMATION, "Success", 
                    "Report saved successfully to:\n" + file.getAbsolutePath());
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to save report to file.");
            }
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

