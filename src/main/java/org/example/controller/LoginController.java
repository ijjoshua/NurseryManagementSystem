package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Controller for the login view.
 * Handles user authentication before accessing the main application.
 */
public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "admin123";

    @FXML
    public void initialize() {
        // Allow Enter key to trigger login
        usernameField.setOnKeyPressed(this::handleKeyPress);
        passwordField.setOnKeyPressed(this::handleKeyPress);
        
        // Add hover effects to login button
        loginButton.setOnMouseEntered(e -> {
            loginButton.setStyle("-fx-background-color: linear-gradient(to right, #5568d3 0%, #6a3f8f 100%); " +
                    "-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold; " +
                    "-fx-background-radius: 10; -fx-pref-width: 100%; -fx-pref-height: 60; -fx-cursor: hand; " +
                    "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.5), 10, 0, 0, 4);");
        });
        
        loginButton.setOnMouseExited(e -> {
            loginButton.setStyle("-fx-background-color: linear-gradient(to right, #667eea 0%, #764ba2 100%); " +
                    "-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold; " +
                    "-fx-background-radius: 10; -fx-pref-width: 100%; -fx-pref-height: 60; -fx-cursor: hand; " +
                    "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.4), 8, 0, 0, 3);");
        });
        
        // Add focus effects to text fields
        usernameField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                usernameField.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                        "-fx-border-color: #667eea; -fx-border-radius: 10; -fx-border-width: 2; " +
                        "-fx-padding: 14; -fx-font-size: 14px; -fx-pref-width: 100%; -fx-pref-height: 48;");
            } else {
                usernameField.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10; " +
                        "-fx-border-color: #e1e8ed; -fx-border-radius: 10; -fx-border-width: 2; " +
                        "-fx-padding: 14; -fx-font-size: 14px; -fx-pref-width: 100%; -fx-pref-height: 48;");
            }
        });
        
        passwordField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                passwordField.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                        "-fx-border-color: #667eea; -fx-border-radius: 10; -fx-border-width: 2; " +
                        "-fx-padding: 14; -fx-font-size: 14px; -fx-pref-width: 100%; -fx-pref-height: 48;");
            } else {
                passwordField.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10; " +
                        "-fx-border-color: #e1e8ed; -fx-border-radius: 10; -fx-border-width: 2; " +
                        "-fx-padding: 14; -fx-font-size: 14px; -fx-pref-width: 100%; -fx-pref-height: 48;");
            }
        });
        
        // Focus on username field when window opens
        usernameField.requestFocus();
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Login Failed", 
                "Please enter both username and password.");
            return;
        }

        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            // Successful login - open main application
            openMainApplication();
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", 
                "Invalid username or password. Please try again.");
            passwordField.clear();
            passwordField.requestFocus();
        }
    }

    private void handleKeyPress(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            handleLogin();
        }
    }

    private void openMainApplication() {
        try {
            // Load main view
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/view/MainView.fxml"));
            Parent root = loader.load();
            
            // Get current stage and replace scene
            Stage stage = (Stage) loginButton.getScene().getWindow();
            Scene scene = new Scene(root, 1200, 800);
            stage.setScene(scene);
            stage.setTitle("Nursery School Management System");
            stage.setMinWidth(1200);
            stage.setMinHeight(750);
            stage.centerOnScreen();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", 
                "Failed to load main application: " + e.getMessage());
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

