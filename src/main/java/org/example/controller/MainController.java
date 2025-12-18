package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Main controller for the application.
 * Implements MVC pattern - Controller component.
 */
public class MainController {
    @FXML
    private BorderPane mainPane;

    @FXML
    private Button studentsButton;

    @FXML
    private Button teachersButton;

    @FXML
    private Button classesButton;

    @FXML
    private Button attendanceButton;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button reportsButton;

    @FXML
    private Button coursesButton;

    @FXML
    private Button marksButton;

    @FXML
    private Button logoutButton;

    @FXML
    private Label userLabel;

    @FXML
    public void initialize() {
        loadDashboard();
    }

    @FXML
    private void loadStudentsView() {
        loadView("/org/example/view/StudentsView.fxml");
    }

    @FXML
    private void loadTeachersView() {
        loadView("/org/example/view/TeachersView.fxml");
    }

    @FXML
    private void loadClassesView() {
        loadView("/org/example/view/ClassesView.fxml");
    }

    @FXML
    private void loadAttendanceView() {
        loadView("/org/example/view/AttendanceView.fxml");
    }

    @FXML
    private void loadDashboard() {
        loadView("/org/example/view/DashboardView.fxml");
    }

    @FXML
    private void loadReportsView() {
        loadView("/org/example/view/ReportsView.fxml");
    }

    @FXML
    private void loadCoursesView() {
        loadView("/org/example/view/CoursesView.fxml");
    }

    @FXML
    private void loadMarksView() {
        loadView("/org/example/view/MarksView.fxml");
    }

    @FXML
    private void handleLogout() {
        try {
            // Show confirmation
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Logout");
            alert.setHeaderText("Confirm Logout");
            alert.setContentText("Are you sure you want to logout?");
            
            alert.showAndWait().ifPresent(response -> {
                if (response == javafx.scene.control.ButtonType.OK) {
                    // Load login view
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/view/LoginView.fxml"));
                        Parent root = loader.load();
                        Stage stage = (Stage) logoutButton.getScene().getWindow();
                        Scene scene = new Scene(root, 1000, 900);
                        stage.setScene(scene);
                        stage.setTitle("Nursery School Management System - Login");
                        stage.setResizable(false);
                        stage.centerOnScreen();
                    } catch (IOException e) {
                        showAlert(Alert.AlertType.ERROR, "Error", "Failed to load login screen: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Logout failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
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

