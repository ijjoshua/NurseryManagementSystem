package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.service.ReportService;
import java.io.File;
import java.time.LocalDate;

/**
 * Controller for reports view.
 * Handles report generation for students, teachers, attendance, and classes.
 */
public class ReportsController {
    @FXML
    private Button generateStudentReportButton;

    @FXML
    private Button generateTeacherReportButton;

    @FXML
    private Button generateAttendanceReportButton;

    @FXML
    private Button generateClassReportButton;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TextArea reportPreviewArea;

    private final ReportService reportService;

    public ReportsController() {
        this.reportService = new ReportService();
    }

    @FXML
    public void initialize() {
        // Set default date range for attendance report (last 30 days)
        endDatePicker.setValue(LocalDate.now());
        startDatePicker.setValue(LocalDate.now().minusDays(30));
    }

    @FXML
    private void handleGenerateStudentReport() {
        try {
            String report = reportService.generateStudentReport();
            reportPreviewArea.setText(report);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Student report generated successfully!");
            offerSaveToFile(report, "Student_Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate student report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleGenerateTeacherReport() {
        try {
            String report = reportService.generateTeacherReport();
            reportPreviewArea.setText(report);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Teacher report generated successfully!");
            offerSaveToFile(report, "Teacher_Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate teacher report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleGenerateAttendanceReport() {
        try {
            LocalDate startDate = startDatePicker.getValue();
            LocalDate endDate = endDatePicker.getValue();

            if (startDate == null || endDate == null) {
                showAlert(Alert.AlertType.WARNING, "Warning", "Please select both start and end dates.");
                return;
            }

            if (startDate.isAfter(endDate)) {
                showAlert(Alert.AlertType.WARNING, "Warning", "Start date cannot be after end date.");
                return;
            }

            String report = reportService.generateAttendanceReport(startDate, endDate);
            reportPreviewArea.setText(report);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Attendance report generated successfully!");
            offerSaveToFile(report, "Attendance_Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate attendance report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleGenerateClassReport() {
        try {
            String report = reportService.generateClassReport();
            reportPreviewArea.setText(report);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Class report generated successfully!");
            offerSaveToFile(report, "Class_Report");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate class report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void offerSaveToFile(String reportContent, String defaultFileName) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Save Report");
        alert.setHeaderText("Report Generated");
        alert.setContentText("Do you want to save this report to a file?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                saveReportToFile(reportContent, defaultFileName);
            }
        });
    }

    private void saveReportToFile(String reportContent, String defaultFileName) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Report");
        fileChooser.setInitialFileName(defaultFileName + "_" + LocalDate.now() + ".txt");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        Stage stage = (Stage) reportPreviewArea.getScene().getWindow();
        File file = fileChooser.showSaveDialog(stage);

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

