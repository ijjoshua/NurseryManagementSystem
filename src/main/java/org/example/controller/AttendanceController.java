package org.example.controller;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.Attendance;
import org.example.model.Student;
import org.example.model.Teacher;
import org.example.service.AttendanceService;
import org.example.service.StudentService;
import org.example.service.TeacherService;
import java.time.LocalDate;

/**
 * Controller for attendance management view.
 */
public class AttendanceController {
    @FXML
    private TableView<StudentAttendanceRow> studentsTable;

    @FXML
    private TableColumn<StudentAttendanceRow, String> studentNameColumn;

    @FXML
    private TableColumn<StudentAttendanceRow, String> studentClassColumn;

    @FXML
    private TableColumn<StudentAttendanceRow, Boolean> studentPresentColumn;

    @FXML
    private TableView<TeacherAttendanceRow> teachersTable;

    @FXML
    private TableColumn<TeacherAttendanceRow, String> teacherNameColumn;

    @FXML
    private TableColumn<TeacherAttendanceRow, String> teacherClassColumn;

    @FXML
    private TableColumn<TeacherAttendanceRow, Boolean> teacherPresentColumn;

    @FXML
    private DatePicker datePicker;

    @FXML
    private Button loadButton;

    @FXML
    private Button saveAllButton;

    private final AttendanceService attendanceService;
    private final StudentService studentService;
    private final TeacherService teacherService;
    private final ObservableList<StudentAttendanceRow> studentsList;
    private final ObservableList<TeacherAttendanceRow> teachersList;

    public AttendanceController() {
        this.attendanceService = new AttendanceService();
        this.studentService = new StudentService();
        this.teacherService = new TeacherService();
        this.studentsList = FXCollections.observableArrayList();
        this.teachersList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTables();
        datePicker.setValue(LocalDate.now());
        loadAttendance();
    }

    private void setupTables() {
        // Student table setup
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        studentClassColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        studentPresentColumn.setCellValueFactory(new PropertyValueFactory<>("present"));
        studentPresentColumn.setCellFactory(CheckBoxTableCell.forTableColumn(studentPresentColumn));
        studentsTable.setEditable(true);
        studentsTable.setItems(studentsList);

        // Teacher table setup
        teacherNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        teacherClassColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        teacherPresentColumn.setCellValueFactory(new PropertyValueFactory<>("present"));
        teacherPresentColumn.setCellFactory(CheckBoxTableCell.forTableColumn(teacherPresentColumn));
        teachersTable.setEditable(true);
        teachersTable.setItems(teachersList);
    }

    @FXML
    private void handleLoadAttendance() {
        loadAttendance();
    }

    private void loadAttendance() {
        LocalDate selectedDate = datePicker.getValue();
        if (selectedDate == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a date");
            return;
        }

        // Load all students
        studentsList.clear();
        for (Student student : studentService.getAllStudents()) {
            StudentAttendanceRow row = new StudentAttendanceRow(
                student.getStudentId(),
                student.getFullName(),
                student.getClassName()
            );
            
            // Check if attendance exists for this date
            Attendance attendance = attendanceService.getAttendanceByDate(selectedDate).stream()
                .filter(a -> a.getStudentId() != null && a.getStudentId().equals(student.getStudentId()))
                .findFirst()
                .orElse(null);
            
            if (attendance != null) {
                row.setPresent(attendance.isPresent());
            }
            
            studentsList.add(row);
        }

        // Load all teachers
        teachersList.clear();
        for (Teacher teacher : teacherService.getAllTeachers()) {
            TeacherAttendanceRow row = new TeacherAttendanceRow(
                teacher.getTeacherId(),
                teacher.getFullName(),
                teacher.getClassName() != null ? teacher.getClassName() : "N/A"
            );
            
            // Check if attendance exists for this date
            Attendance attendance = attendanceService.getTeacherAttendanceByDate(selectedDate).stream()
                .filter(a -> a.getTeacherId() != null && a.getTeacherId().equals(teacher.getTeacherId()))
                .findFirst()
                .orElse(null);
            
            if (attendance != null) {
                row.setPresent(attendance.isPresent());
            }
            
            teachersList.add(row);
        }
    }

    @FXML
    private void handleSaveAllAttendance() {
        LocalDate selectedDate = datePicker.getValue();
        if (selectedDate == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a date");
            return;
        }

        try {
            // Save student attendance
            for (StudentAttendanceRow row : studentsList) {
                attendanceService.markAttendance(
                    row.getStudentId(),
                    selectedDate,
                    row.isPresent(),
                    ""
                );
            }

            // Save teacher attendance
            for (TeacherAttendanceRow row : teachersList) {
                attendanceService.markTeacherAttendance(
                    row.getTeacherId(),
                    selectedDate,
                    row.isPresent(),
                    ""
                );
            }

            showAlert(Alert.AlertType.INFORMATION, "Success", 
                "Attendance saved successfully for " + selectedDate.toString() + "!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Wrapper class for student attendance rows in the table.
     */
    public static class StudentAttendanceRow {
        private final String studentId;
        private final StringProperty name;
        private final StringProperty className;
        private final BooleanProperty present;

        public StudentAttendanceRow(String studentId, String name, String className) {
            this.studentId = studentId;
            this.name = new SimpleStringProperty(name);
            this.className = new SimpleStringProperty(className);
            this.present = new SimpleBooleanProperty(false);
        }

        public String getStudentId() {
            return studentId;
        }

        public String getName() {
            return name.get();
        }

        public StringProperty nameProperty() {
            return name;
        }

        public String getClassName() {
            return className.get();
        }

        public StringProperty classNameProperty() {
            return className;
        }

        public boolean isPresent() {
            return present.get();
        }

        public BooleanProperty presentProperty() {
            return present;
        }

        public void setPresent(boolean present) {
            this.present.set(present);
        }
    }

    /**
     * Wrapper class for teacher attendance rows in the table.
     */
    public static class TeacherAttendanceRow {
        private final String teacherId;
        private final StringProperty name;
        private final StringProperty className;
        private final BooleanProperty present;

        public TeacherAttendanceRow(String teacherId, String name, String className) {
            this.teacherId = teacherId;
            this.name = new SimpleStringProperty(name);
            this.className = new SimpleStringProperty(className);
            this.present = new SimpleBooleanProperty(false);
        }

        public String getTeacherId() {
            return teacherId;
        }

        public String getName() {
            return name.get();
        }

        public StringProperty nameProperty() {
            return name;
        }

        public String getClassName() {
            return className.get();
        }

        public StringProperty classNameProperty() {
            return className;
        }

        public boolean isPresent() {
            return present.get();
        }

        public BooleanProperty presentProperty() {
            return present;
        }

        public void setPresent(boolean present) {
            this.present.set(present);
        }
    }
}
