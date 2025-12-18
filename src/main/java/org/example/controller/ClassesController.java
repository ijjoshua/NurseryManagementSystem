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
import org.example.model.ClassRoom;
import org.example.service.ClassRoomService;

/**
 * Controller for classroom management view.
 */
public class ClassesController {
    @FXML
    private TableView<ClassRoom> classesTable;

    @FXML
    private TableColumn<ClassRoom, String> nameColumn;

    @FXML
    private TableColumn<ClassRoom, String> ageGroupColumn;

    @FXML
    private TableColumn<ClassRoom, Integer> capacityColumn;

    @FXML
    private TableColumn<ClassRoom, Integer> enrollmentColumn;

    @FXML
    private TextField classNameField;

    @FXML
    private TextField teacherIdField;

    @FXML
    private TextField capacityField;

    @FXML
    private TextField ageGroupField;

    @FXML
    private Button addButton;

    @FXML
    private Button updateButton;

    @FXML
    private Button deleteButton;

    private final ClassRoomService classRoomService;
    private final ObservableList<ClassRoom> classesList;

    public ClassesController() {
        this.classRoomService = new ClassRoomService();
        this.classesList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        loadClasses();
    }

    private void setupTable() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        ageGroupColumn.setCellValueFactory(new PropertyValueFactory<>("ageGroup"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        enrollmentColumn.setCellValueFactory(new PropertyValueFactory<>("currentEnrollment"));
        classesTable.setItems(classesList);
    }

    private void loadClasses() {
        classesList.clear();
        classesList.addAll(classRoomService.getAllClassRooms());
    }

    @FXML
    private void handleAdd() {
        try {
            int capacity = Integer.parseInt(capacityField.getText());
            ClassRoom classRoom = classRoomService.createClassRoom(
                classNameField.getText(),
                teacherIdField.getText().isEmpty() ? null : teacherIdField.getText(),
                capacity,
                ageGroupField.getText()
            );
            classesList.add(classRoom);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Class added successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        ClassRoom selected = classesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a class to update");
            return;
        }
        try {
            selected.setTeacherId(teacherIdField.getText().isEmpty() ? null : teacherIdField.getText());
            selected.setCapacity(Integer.parseInt(capacityField.getText()));
            selected.setAgeGroup(ageGroupField.getText());
            classRoomService.updateClassRoom(selected);
            classesTable.refresh();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Class updated successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        ClassRoom selected = classesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a class to delete");
            return;
        }
        if (classRoomService.deleteClassRoom(selected.getClassName())) {
            classesList.remove(selected);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Class deleted successfully!");
        }
    }

    @FXML
    private void handleTableClick() {
        ClassRoom selected = classesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            classNameField.setText(selected.getClassName());
            teacherIdField.setText(selected.getTeacherId() != null ? selected.getTeacherId() : "");
            capacityField.setText(String.valueOf(selected.getCapacity()));
            ageGroupField.setText(selected.getAgeGroup());
        }
    }

    private void clearFields() {
        classNameField.clear();
        teacherIdField.clear();
        capacityField.clear();
        ageGroupField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

