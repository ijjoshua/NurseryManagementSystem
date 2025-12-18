package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.Teacher;
import org.example.service.TeacherService;

/**
 * Controller for teacher management view.
 */
public class TeachersController {
    @FXML
    private TableView<Teacher> teachersTable;

    @FXML
    private TableColumn<Teacher, String> idColumn;

    @FXML
    private TableColumn<Teacher, String> nameColumn;

    @FXML
    private TableColumn<Teacher, String> emailColumn;

    @FXML
    private TableColumn<Teacher, String> classNameColumn;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField specializationField;

    @FXML
    private TextField classNameField;

    @FXML
    private Button addButton;

    @FXML
    private Button updateButton;

    @FXML
    private Button deleteButton;

    private final TeacherService teacherService;
    private final ObservableList<Teacher> teachersList;

    public TeachersController() {
        this.teacherService = new TeacherService();
        this.teachersList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        loadTeachers();
    }

    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("teacherId"));
        nameColumn.setCellValueFactory(cellData -> 
            javafx.beans.binding.Bindings.concat(
                cellData.getValue().getFirstName(), " ", 
                cellData.getValue().getLastName()
            )
        );
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        classNameColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        teachersTable.setItems(teachersList);
    }

    private void loadTeachers() {
        teachersList.clear();
        teachersList.addAll(teacherService.getAllTeachers());
    }

    @FXML
    private void handleAdd() {
        try {
            Teacher teacher = teacherService.createTeacher(
                firstNameField.getText(),
                lastNameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                specializationField.getText(),
                classNameField.getText()
            );
            teachersList.add(teacher);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Teacher added successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        Teacher selected = teachersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a teacher to update");
            return;
        }
        try {
            selected.setFirstName(firstNameField.getText());
            selected.setLastName(lastNameField.getText());
            selected.setEmail(emailField.getText());
            selected.setPhoneNumber(phoneField.getText());
            selected.setSpecialization(specializationField.getText());
            selected.setClassName(classNameField.getText());
            teacherService.updateTeacher(selected);
            teachersTable.refresh();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Teacher updated successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Teacher selected = teachersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a teacher to delete");
            return;
        }
        if (teacherService.deleteTeacher(selected.getTeacherId())) {
            teachersList.remove(selected);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Teacher deleted successfully!");
        }
    }

    @FXML
    private void handleTableClick() {
        Teacher selected = teachersTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            firstNameField.setText(selected.getFirstName());
            lastNameField.setText(selected.getLastName());
            emailField.setText(selected.getEmail());
            phoneField.setText(selected.getPhoneNumber());
            specializationField.setText(selected.getSpecialization());
            classNameField.setText(selected.getClassName());
        }
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        phoneField.clear();
        specializationField.clear();
        classNameField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

