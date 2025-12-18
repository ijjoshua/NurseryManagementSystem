package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.Student;
import org.example.model.ClassRoom;
import org.example.service.StudentService;
import org.example.service.ClassRoomService;
import java.time.LocalDate;
import java.util.stream.Collectors;

/**
 * Controller for student management view.
 * Implements MVC pattern.
 */
public class StudentsController {
    @FXML
    private TableView<Student> studentsTable;

    @FXML
    private TableColumn<Student, String> idColumn;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TableColumn<Student, String> classNameColumn;

    @FXML
    private TableColumn<Student, String> parentColumn;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private DatePicker dateOfBirthField;

    @FXML
    private TextField parentNameField;

    @FXML
    private TextField parentContactField;

    @FXML
    private TextField addressField;

    @FXML
    private ComboBox<String> classNameField;

    @FXML
    private Button addButton;

    @FXML
    private Button updateButton;

    @FXML
    private Button deleteButton;

    private final StudentService studentService;
    private final ClassRoomService classRoomService;
    private final ObservableList<Student> studentsList;

    public StudentsController() {
        this.studentService = new StudentService();
        this.classRoomService = new ClassRoomService();
        this.studentsList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        loadStudents();
        loadClasses();
    }

    private void loadClasses() {
        // Populate ComboBox with available classes
        classNameField.getItems().clear();
        classNameField.getItems().addAll(
            classRoomService.getAllClassRooms().stream()
                .map(ClassRoom::getClassName)
                .collect(Collectors.toList())
        );
    }

    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameColumn.setCellValueFactory(cellData -> 
            javafx.beans.binding.Bindings.concat(
                cellData.getValue().getFirstName(), " ", 
                cellData.getValue().getLastName()
            )
        );
        classNameColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        parentColumn.setCellValueFactory(new PropertyValueFactory<>("parentName"));
        studentsTable.setItems(studentsList);
    }

    private void loadStudents() {
        studentsList.clear();
        studentsList.addAll(studentService.getAllStudents());
    }

    @FXML
    private void handleAdd() {
        try {
            LocalDate dob = dateOfBirthField.getValue();
            if (dob == null) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select date of birth");
                return;
            }
            
            String selectedClass = classNameField.getValue();
            if (selectedClass == null || selectedClass.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a class");
                return;
            }
            
            Student student = studentService.createStudent(
                firstNameField.getText(),
                lastNameField.getText(),
                dob,
                parentNameField.getText(),
                parentContactField.getText(),
                addressField.getText(),
                selectedClass
            );
            studentsList.add(student);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Student added successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Registration Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        Student selected = studentsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a student to update");
            return;
        }
        try {
            LocalDate dob = dateOfBirthField.getValue();
            if (dob == null) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select date of birth");
                return;
            }
            
            String selectedClass = classNameField.getValue();
            if (selectedClass == null || selectedClass.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a class");
                return;
            }
            
            selected.setFirstName(firstNameField.getText());
            selected.setLastName(lastNameField.getText());
            selected.setDateOfBirth(dob);
            selected.setParentName(parentNameField.getText());
            selected.setParentContact(parentContactField.getText());
            selected.setAddress(addressField.getText());
            selected.setClassName(selectedClass);
            studentService.updateStudent(selected);
            studentsTable.refresh();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Student updated successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Update Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Student selected = studentsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a student to delete");
            return;
        }
        if (studentService.deleteStudent(selected.getStudentId())) {
            studentsList.remove(selected);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Student deleted successfully!");
        }
    }

    @FXML
    private void handleTableClick() {
        Student selected = studentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            firstNameField.setText(selected.getFirstName());
            lastNameField.setText(selected.getLastName());
            dateOfBirthField.setValue(selected.getDateOfBirth());
            parentNameField.setText(selected.getParentName());
            parentContactField.setText(selected.getParentContact());
            addressField.setText(selected.getAddress());
            
            // Set class name - add to list if not present
            String className = selected.getClassName();
            if (className != null && !classNameField.getItems().contains(className)) {
                classNameField.getItems().add(className);
            }
            classNameField.setValue(className);
        }
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        dateOfBirthField.setValue(null);
        parentNameField.clear();
        parentContactField.clear();
        addressField.clear();
        classNameField.setValue(null);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

