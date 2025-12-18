package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import org.example.model.Course;
import org.example.model.Mark;
import org.example.model.Student;
import org.example.service.CourseService;
import org.example.service.MarkService;
import org.example.service.StudentService;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Controller for marks management view.
 */
public class MarksController {
    @FXML
    private TableView<Mark> marksTable;

    @FXML
    private TableColumn<Mark, String> studentNameColumn;

    @FXML
    private TableColumn<Mark, String> courseNameColumn;

    @FXML
    private TableColumn<Mark, Double> scoreColumn;

    @FXML
    private TableColumn<Mark, String> gradeColumn;

    @FXML
    private TableColumn<Mark, String> examTypeColumn;

    @FXML
    private TableColumn<Mark, LocalDate> examDateColumn;

    @FXML
    private ComboBox<Student> studentComboBox;

    @FXML
    private ComboBox<Course> courseComboBox;

    @FXML
    private TextField scoreField;

    @FXML
    private DatePicker examDatePicker;

    @FXML
    private TextField examTypeField;

    @FXML
    private TextArea remarksField;

    @FXML
    private ComboBox<Student> downloadStudentComboBox;

    @FXML
    private Button addButton;

    @FXML
    private Button updateButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button downloadButton;

    private final MarkService markService;
    private final StudentService studentService;
    private final CourseService courseService;
    private final ObservableList<Mark> marksList;
    private final ObservableList<Student> studentsList;
    private final ObservableList<Course> coursesList;

    public MarksController() {
        this.markService = new MarkService();
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.marksList = FXCollections.observableArrayList();
        this.studentsList = FXCollections.observableArrayList();
        this.coursesList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupComboBoxes();
        loadMarks();
        loadStudents();
        loadCourses();
        examDatePicker.setValue(LocalDate.now());
    }

    private void setupTable() {
        studentNameColumn.setCellValueFactory(cellData -> {
            Mark mark = cellData.getValue();
            if (mark != null && mark.getStudentId() != null) {
                try {
                    Student student = studentService.getStudentById(mark.getStudentId());
                    return new javafx.beans.property.SimpleStringProperty(student.getFullName());
                } catch (Exception e) {
                    return new javafx.beans.property.SimpleStringProperty("N/A");
                }
            }
            return new javafx.beans.property.SimpleStringProperty("N/A");
        });
        courseNameColumn.setCellValueFactory(cellData -> {
            Mark mark = cellData.getValue();
            if (mark != null && mark.getCourseId() != null) {
                try {
                    Course course = courseService.getCourseById(mark.getCourseId());
                    return new javafx.beans.property.SimpleStringProperty(course.getCourseName());
                } catch (Exception e) {
                    return new javafx.beans.property.SimpleStringProperty("N/A");
                }
            }
            return new javafx.beans.property.SimpleStringProperty("N/A");
        });
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));
        gradeColumn.setCellValueFactory(new PropertyValueFactory<>("grade"));
        examTypeColumn.setCellValueFactory(new PropertyValueFactory<>("examType"));
        examDateColumn.setCellValueFactory(new PropertyValueFactory<>("examDate"));
        marksTable.setItems(marksList);
    }

    private void setupComboBoxes() {
        // Setup student combo boxes
        studentComboBox.setCellFactory(param -> new javafx.scene.control.ListCell<Student>() {
            @Override
            protected void updateItem(Student student, boolean empty) {
                super.updateItem(student, empty);
                if (empty || student == null) {
                    setText(null);
                } else {
                    setText(student.getFullName() + " (" + student.getStudentId() + ")");
                }
            }
        });

        studentComboBox.setButtonCell(new javafx.scene.control.ListCell<Student>() {
            @Override
            protected void updateItem(Student student, boolean empty) {
                super.updateItem(student, empty);
                if (empty || student == null) {
                    setText(null);
                } else {
                    setText(student.getFullName() + " (" + student.getStudentId() + ")");
                }
            }
        });

        downloadStudentComboBox.setCellFactory(studentComboBox.getCellFactory());
        downloadStudentComboBox.setButtonCell(studentComboBox.getButtonCell());

        // Setup course combo box
        courseComboBox.setCellFactory(param -> new javafx.scene.control.ListCell<Course>() {
            @Override
            protected void updateItem(Course course, boolean empty) {
                super.updateItem(course, empty);
                if (empty || course == null) {
                    setText(null);
                } else {
                    setText(course.getCourseName() + " (" + course.getCourseId() + ")");
                }
            }
        });

        courseComboBox.setButtonCell(new javafx.scene.control.ListCell<Course>() {
            @Override
            protected void updateItem(Course course, boolean empty) {
                super.updateItem(course, empty);
                if (empty || course == null) {
                    setText(null);
                } else {
                    setText(course.getCourseName() + " (" + course.getCourseId() + ")");
                }
            }
        });

        studentComboBox.setItems(studentsList);
        downloadStudentComboBox.setItems(studentsList);
        courseComboBox.setItems(coursesList);
    }

    private void loadStudents() {
        studentsList.clear();
        studentsList.addAll(studentService.getAllStudents());
    }

    private void loadCourses() {
        coursesList.clear();
        coursesList.addAll(courseService.getAllCourses());
    }

    private void loadMarks() {
        marksList.clear();
        marksList.addAll(markService.getAllMarks());
    }

    @FXML
    private void handleAdd() {
        try {
            Student selectedStudent = studentComboBox.getSelectionModel().getSelectedItem();
            if (selectedStudent == null) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a student");
                return;
            }

            Course selectedCourse = courseComboBox.getSelectionModel().getSelectedItem();
            if (selectedCourse == null) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a course");
                return;
            }

            if (scoreField.getText().trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter a score");
                return;
            }

            double score = Double.parseDouble(scoreField.getText().trim());
            if (score < 0 || score > 100) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Score must be between 0 and 100");
                return;
            }

            if (examDatePicker.getValue() == null) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select exam date");
                return;
            }

            Mark mark = markService.addMark(
                selectedStudent.getStudentId(),
                selectedCourse.getCourseId(),
                score,
                examDatePicker.getValue(),
                examTypeField.getText().trim(),
                remarksField.getText().trim()
            );

            marksList.add(mark);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Mark added successfully!");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid score format. Please enter a number.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        Mark selected = marksTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a mark to update");
            return;
        }
        try {
            double score = Double.parseDouble(scoreField.getText().trim());
            if (score < 0 || score > 100) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Score must be between 0 and 100");
                return;
            }

            selected.setScore(score);
            selected.setExamDate(examDatePicker.getValue());
            selected.setExamType(examTypeField.getText().trim());
            selected.setRemarks(remarksField.getText().trim());

            markService.updateMark(selected);
            marksTable.refresh();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Mark updated successfully!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Mark selected = marksTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a mark to delete");
            return;
        }
        if (markService.deleteMark(selected.getMarkId())) {
            marksList.remove(selected);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Mark deleted successfully!");
        }
    }

    @FXML
    private void handleTableClick() {
        Mark selected = marksTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                Student student = studentService.getStudentById(selected.getStudentId());
                studentComboBox.getSelectionModel().select(student);
            } catch (Exception e) {
                // Student not found
            }

            try {
                Course course = courseService.getCourseById(selected.getCourseId());
                courseComboBox.getSelectionModel().select(course);
            } catch (Exception e) {
                // Course not found
            }

            scoreField.setText(String.valueOf(selected.getScore()));
            examDatePicker.setValue(selected.getExamDate());
            examTypeField.setText(selected.getExamType() != null ? selected.getExamType() : "");
            remarksField.setText(selected.getRemarks() != null ? selected.getRemarks() : "");
        }
    }

    @FXML
    private void handleDownloadMarks() {
        Student selectedStudent = downloadStudentComboBox.getSelectionModel().getSelectedItem();
        if (selectedStudent == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a student to download marks");
            return;
        }

        try {
            // Generate marks report
            String report = markService.generateMarksReport(selectedStudent.getStudentId());

            // Show file chooser
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Marks Report");
            fileChooser.setInitialFileName(selectedStudent.getStudentId() + "_Marks_Report.txt");
            fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
            );

            File file = fileChooser.showSaveDialog(downloadButton.getScene().getWindow());
            if (file != null) {
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write(report);
                    showAlert(Alert.AlertType.INFORMATION, "Success", 
                        "Marks report downloaded successfully!\nSaved to: " + file.getAbsolutePath());
                } catch (IOException e) {
                    showAlert(Alert.AlertType.ERROR, "Error", "Failed to save file: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    private void clearFields() {
        studentComboBox.getSelectionModel().clearSelection();
        courseComboBox.getSelectionModel().clearSelection();
        scoreField.clear();
        examDatePicker.setValue(LocalDate.now());
        examTypeField.clear();
        remarksField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

