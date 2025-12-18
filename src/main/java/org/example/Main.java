package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main entry point for the Nursery School Management System.
 * This application follows MVC architecture pattern.
 * Starts with a login screen before accessing the main application.
 */
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load login view first
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/view/LoginView.fxml"));
        Scene scene = new Scene(loader.load(), 700, 900);
        
        primaryStage.setTitle("Nursery School Management System - Login");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}