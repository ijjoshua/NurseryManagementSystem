# 🌱 Nursery School Management System

A comprehensive desktop application for managing nursery school operations including students, teachers, classes, and attendance records.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Design Patterns](#design-patterns)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running the Application](#running-the-application)
- [Testing](#testing)
- [Docker Support](#docker-support)
- [Architecture](#architecture)

## ✨ Features

- **Student Management**: Add, update, delete, and view student information
- **Teacher Management**: Manage teacher profiles and assignments
- **Class Management**: Create and manage classrooms with capacity tracking
- **Attendance Tracking**: Mark and view student attendance records
- **Dashboard**: Overview of system statistics
- **Modern UI/UX**: Beautiful and intuitive JavaFX interface

## 🛠 Technologies Used

- **Java 17**: Programming language
- **JavaFX 17**: UI framework
- **Maven**: Build and dependency management
- **JUnit 5**: Unit testing framework
- **Docker**: Containerization

## 📁 Project Structure

```
NurseryManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── Main.java                    # Application entry point
│   │   │       ├── model/                       # Domain models
│   │   │       │   ├── Student.java
│   │   │       │   ├── Teacher.java
│   │   │       │   ├── Attendance.java
│   │   │       │   └── ClassRoom.java
│   │   │       ├── repository/                  # Data access layer (Repository pattern)
│   │   │       │   ├── StudentRepository.java
│   │   │       │   ├── TeacherRepository.java
│   │   │       │   ├── AttendanceRepository.java
│   │   │       │   └── ClassRoomRepository.java
│   │   │       ├── service/                     # Business logic layer
│   │   │       │   ├── StudentService.java
│   │   │       │   ├── TeacherService.java
│   │   │       │   ├── AttendanceService.java
│   │   │       │   └── ClassRoomService.java
│   │   │       └── controller/                  # MVC Controllers
│   │   │           ├── MainController.java
│   │   │           ├── StudentsController.java
│   │   │           ├── TeachersController.java
│   │   │           ├── ClassesController.java
│   │   │           ├── AttendanceController.java
│   │   │           └── DashboardController.java
│   │   └── resources/
│   │       └── org/example/view/                # FXML UI views
│   │           ├── MainView.fxml
│   │           ├── DashboardView.fxml
│   │           ├── StudentsView.fxml
│   │           ├── TeachersView.fxml
│   │           ├── ClassesView.fxml
│   │           └── AttendanceView.fxml
│   └── test/
│       └── java/org/example/service/             # Unit tests
│           ├── StudentServiceTest.java
│           ├── TeacherServiceTest.java
│           ├── AttendanceServiceTest.java
│           └── ClassRoomServiceTest.java
├── pom.xml                                       # Maven configuration
├── Dockerfile                                    # Docker configuration
├── docker-compose.yml                            # Docker Compose configuration
└── README.md                                     # This file
```

## 🎨 Design Patterns

### 1. **MVC (Model-View-Controller) Pattern**
   - **Model**: Domain entities (Student, Teacher, Attendance, ClassRoom)
   - **View**: FXML files defining the UI
   - **Controller**: Java controllers handling user interactions

### 2. **Singleton Pattern**
   - Implemented in all Repository classes to ensure single instance
   - Provides centralized data access

### 3. **Repository Pattern**
   - Abstracts data access logic
   - Provides clean separation between business logic and data storage

## 📋 Prerequisites

Before running this application, ensure you have:

1. **Java Development Kit (JDK) 17** or higher
   - Download from: https://adoptium.net/
   - Verify installation: `java -version`

2. **Apache Maven 3.8+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **IntelliJ IDEA** (Recommended IDE)
   - Download from: https://www.jetbrains.com/idea/

4. **JavaFX SDK 17** (Included via Maven dependencies)

## 🚀 Setup Instructions

### Step 1: Clone or Download the Project

```bash
git clone <repository-url>
cd NurseryManagementSystem
```

### Step 2: Open Project in IntelliJ IDEA

1. Launch IntelliJ IDEA
2. Click **File** → **Open**
3. Navigate to the project directory (`NurseryManagementSystem`)
4. Select the folder and click **OK**
5. IntelliJ will automatically detect it as a Maven project and import dependencies

### Step 3: Configure JavaFX in IntelliJ IDEA

1. Go to **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. Under **Project Settings** → **Project**:
   - Set **Project SDK** to Java 17
   - Set **Project language level** to 17
3. Under **Project Settings** → **Modules**:
   - Ensure your module is selected
   - Check that Java 17 is selected
4. Click **Apply** and **OK**

### Step 4: Configure Run Configuration

1. Click **Run** → **Edit Configurations...**
2. Click **+** → **Application**
3. Configure as follows:
   - **Name**: Nursery Management System
   - **Main class**: `org.example.Main`
   - **VM options**: 
     ```
     --module-path /path/to/javafx-sdk-17.0.2/lib --add-modules javafx.controls,javafx.fxml
     ```
     *(Note: If using Maven, JavaFX dependencies are included, so VM options may not be needed)*
   - **Working directory**: `$PROJECT_DIR$`
4. Click **Apply** and **OK**

### Step 5: Build the Project

**Option A: Using IntelliJ IDEA**
- Right-click on `pom.xml` → **Maven** → **Reload Project**
- Wait for dependencies to download
- Click **Build** → **Build Project** (Ctrl+F9)

**Option B: Using Command Line**
```bash
mvn clean install
```

## ▶️ Running the Application

### Method 1: Run from IntelliJ IDEA

1. Open `src/main/java/org/example/Main.java`
2. Click the green **Run** button (▶) next to the `main` method
   - Or press **Shift+F10**
   - Or right-click on `Main.java` → **Run 'Main.main()'**

### Method 2: Run Using Maven

```bash
mvn clean javafx:run
```

### Method 3: Run from Command Line

```bash
# Build the project first
mvn clean package

# Run the JAR file
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -jar target/NurseryManagementSystem-1.0-SNAPSHOT.jar
```

## 🧪 Testing

### Run All Tests

**In IntelliJ IDEA:**
1. Right-click on `src/test/java` folder
2. Select **Run 'All Tests'**

**Using Maven:**
```bash
mvn test
```

### Run Specific Test Class

**In IntelliJ IDEA:**
1. Open the test file (e.g., `StudentServiceTest.java`)
2. Click the green **Run** button next to the class name

**Using Maven:**
```bash
mvn test -Dtest=StudentServiceTest
```

## 🐳 Docker Support

### Build Docker Image

```bash
docker build -t nursery-management-system .
```

### Run with Docker Compose

```bash
docker-compose up --build
```

**Note**: Since this is a GUI application, running in Docker may require X11 forwarding or running without Docker for better GUI support.

## 🏗 Architecture

### Layered Architecture

```
┌─────────────────────────────────┐
│      Presentation Layer         │
│   (JavaFX Views & Controllers)  │
└──────────────┬──────────────────┘
               │
┌──────────────▼──────────────────┐
│      Business Logic Layer       │
│         (Services)               │
└──────────────┬──────────────────┘
               │
┌──────────────▼──────────────────┐
│      Data Access Layer          │
│      (Repositories)             │
└──────────────┬──────────────────┘
               │
┌──────────────▼──────────────────┐
│      Domain Models              │
│   (Student, Teacher, etc.)      │
└─────────────────────────────────┘
```

## 📊 Software Design Diagrams

### 1. Activity Diagram - Student Registration Process
```
[Start] → [Enter Student Details] → [Validate Input] 
  → {Valid?} → Yes → [Generate Student ID] → [Save to Repository] 
  → [Display Success] → [End]
  → No → [Display Error] → [End]
```

### 2. Data Flow Diagram
```
User Input → Controller → Service Layer → Repository → In-Memory Storage
                ↓
            View Update ← Controller ← Service Layer ← Repository
```

### 3. Sequence Diagram - Add Student
```
User → StudentsController → StudentService → StudentRepository
  → [createStudent()] → [save()] → [Store in List]
  ← [Student Object] ← [Student Object] ← [Success]
  → [Update UI]
```

## 🎯 Testing Plan

### Unit Tests
- ✅ StudentService: Create, Read, Update, Delete operations
- ✅ TeacherService: CRUD operations and validation
- ✅ AttendanceService: Mark attendance and calculate rates
- ✅ ClassRoomService: Class creation and capacity management

### Test Cases Covered
1. **Student Management**
   - Create student with valid data
   - Create student with invalid data (empty fields)
   - Update student information
   - Delete student
   - Retrieve students by class

2. **Teacher Management**
   - Create teacher with valid email
   - Create teacher with invalid email
   - Update and delete teacher

3. **Attendance Management**
   - Mark attendance for existing student
   - Mark attendance for non-existent student (error)
   - Calculate attendance rate

4. **Class Management**
   - Create class with valid capacity
   - Create class with invalid capacity
   - Prevent duplicate class names

## 📝 Code Standards

This project follows **Google Java Style Guide**:
- Proper naming conventions
- Consistent indentation (4 spaces)
- Comprehensive JavaDoc comments
- Proper exception handling
- Clean code principles

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Write/update tests
5. Submit a pull request

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

Created as part of Final Exam Project - Nursery School Management System

## 🐛 Troubleshooting

### Issue: JavaFX runtime components are missing
**Solution**: Ensure JavaFX dependencies are properly included in `pom.xml` and Maven has downloaded them.

### Issue: FXML files not found
**Solution**: Ensure FXML files are in `src/main/resources/org/example/view/` directory.

### Issue: Application doesn't start
**Solution**: 
1. Check Java version: `java -version` (should be 17+)
2. Verify Maven dependencies: `mvn dependency:tree`
3. Clean and rebuild: `mvn clean install`

### Issue: Tests fail
**Solution**: Ensure JUnit 5 dependencies are properly configured in `pom.xml`.

---

**Happy Coding! 🌱**

