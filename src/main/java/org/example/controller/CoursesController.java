package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.ClassRoom;
import org.example.model.Course;
import org.example.model.Teacher;
import org.example.service.ClassRoomService;
import org.example.service.CourseService;
import org.example.service.TeacherService;

/**
 * Controller for course management view.
 */
public class CoursesController {
    @FXML
    private TableView<Course> coursesTable;

    @FXML
    private TableColumn<Course, String> courseIdColumn;

    @FXML
    private TableColumn<Course, String> courseNameColumn;

    @FXML
    private TableColumn<Course, String> classColumn;

    @FXML
    private TableColumn<Course, String> teacherColumn;

    @FXML
    private TextField courseNameField;

    @FXML
    private TextArea descriptionField;

    @FXML
    private ComboBox<String> classComboBox;

    @FXML
    private ComboBox<Teacher> teacherComboBox;

    @FXML
    private Button addButton;

    @FXML
    private Button updateButton;

    @FXML
    private Button deleteButton;

    private final CourseService courseService;
    private final ClassRoomService classRoomService;
    private final TeacherService teacherService;
    private final ObservableList<Course> coursesList;
    private final ObservableList<String> classesList;
    private final ObservableList<Teacher> teachersList;

    public CoursesController() {
        this.courseService = new CourseService();
        this.classRoomService = new ClassRoomService();
        this.teacherService = new TeacherService();
        this.coursesList = FXCollections.observableArrayList();
        this.classesList = FXCollections.observableArrayList();
        this.teachersList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupComboBoxes();
        loadCourses();
        loadClasses();
        loadTeachers();
    }

    private void setupTable() {
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        courseNameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        classColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        teacherColumn.setCellValueFactory(cellData -> {
            Course course = cellData.getValue();
            if (course != null && course.getTeacherId() != null && !course.getTeacherId().isEmpty()) {
                try {
                    Teacher teacher = teacherService.getTeacherById(course.getTeacherId());
                    return new javafx.beans.property.SimpleStringProperty(teacher.getFullName());
                } catch (Exception e) {
                    return new javafx.beans.property.SimpleStringProperty("N/A");
                }
            }
            return new javafx.beans.property.SimpleStringProperty("N/A");
        });
        coursesTable.setItems(coursesList);
    }

    private void setupComboBoxes() {
        // Setup teacher combo box
        teacherComboBox.setCellFactory(param -> new javafx.scene.control.ListCell<Teacher>() {
            @Override
            protected void updateItem(Teacher teacher, boolean empty) {
                super.updateItem(teacher, empty);
                if (empty || teacher == null) {
                    setText(null);
                } else {
                    setText(teacher.getFullName() + " (" + teacher.getTeacherId() + ")");
                }
            }
        });

        teacherComboBox.setButtonCell(new javafx.scene.control.ListCell<Teacher>() {
            @Override
            protected void updateItem(Teacher teacher, boolean empty) {
                super.updateItem(teacher, empty);
                if (empty || teacher == null) {
                    setText(null);
                } else {
                    setText(teacher.getFullName() + " (" + teacher.getTeacherId() + ")");
                }
            }
        });

        teacherComboBox.setItems(teachersList);
        classComboBox.setItems(classesList);
    }

    private void loadClasses() {
        classesList.clear();
        classRoomService.getAllClassRooms().forEach(classRoom -> 
            classesList.add(classRoom.getClassName())
        );
    }

    private void loadTeachers() {
        teachersList.clear();
        teachersList.addAll(teacherService.getAllTeachers());
    }

    private void loadCourses() {
        coursesList.clear();
        coursesList.addAll(courseService.getAllCourses());
    }

    @FXML
    private void handleAdd() {
        try {
            String courseName = courseNameField.getText().trim();
            if (courseName.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter course name");
                return;
            }

            String className = classComboBox.getSelectionModel().getSelectedItem();
            if (className == null || className.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a class");
                return;
            }

            Teacher selectedTeacher = teacherComboBox.getSelectionModel().getSelectedItem();
            String teacherId = selectedTeacher != null ? selectedTeacher.getTeacherId() : null;

            Course course = courseService.createCourse(
                courseName,
                descriptionField.getText().trim(),
                className,
                teacherId
            );

            coursesList.add(course);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Course added successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        Course selected = coursesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a course to update");
            return;
        }
        try {
            selected.setCourseName(courseNameField.getText().trim());
            selected.setDescription(descriptionField.getText().trim());
            selected.setClassName(classComboBox.getSelectionModel().getSelectedItem());
            
            Teacher selectedTeacher = teacherComboBox.getSelectionModel().getSelectedItem();
            selected.setTeacherId(selectedTeacher != null ? selectedTeacher.getTeacherId() : null);

            courseService.updateCourse(selected);
            coursesTable.refresh();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Course updated successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Course selected = coursesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a course to delete");
            return;
        }
        if (courseService.deleteCourse(selected.getCourseId())) {
            coursesList.remove(selected);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Course deleted successfully!");
        }
    }

    @FXML
    private void handleTableClick() {
        Course selected = coursesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            courseNameField.setText(selected.getCourseName());
            descriptionField.setText(selected.getDescription() != null ? selected.getDescription() : "");
            classComboBox.getSelectionModel().select(selected.getClassName());
            
            if (selected.getTeacherId() != null && !selected.getTeacherId().isEmpty()) {
                try {
                    Teacher teacher = teacherService.getTeacherById(selected.getTeacherId());
                    teacherComboBox.getSelectionModel().select(teacher);
                } catch (Exception e) {
                    teacherComboBox.getSelectionModel().clearSelection();
                }
            } else {
                teacherComboBox.getSelectionModel().clearSelection();
            }
        }
    }

    private void clearFields() {
        courseNameField.clear();
        descriptionField.clear();
        classComboBox.getSelectionModel().clearSelection();
        teacherComboBox.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

