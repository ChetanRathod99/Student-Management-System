# Student Management System

A Java Swing GUI application for managing student records using Hibernate ORM.

## Features

- **Add Student**: Add new student records with name, marks, age, and password
- **View Student**: View student details by ID
- **Remove Student**: Delete student records
- **Update Student**: Update student name and password

## Requirements

- Java 11 or higher
- MySQL Database
- Maven (for dependency management)

## Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE student_db;
```

2. Update `hibernate.cfg.xml` if your database credentials differ:
   - Username: root
   - Password: database@123
   - Database: student_db

## Running the Application

1. Compile the project:
```bash
mvn clean compile
```

2. Run the application:
```bash
mvn exec:java -Dexec.mainClass="com.main.example.StudentManagement.Main"
```

Or run the `Main.java` class directly from your IDE.

## Project Structure

```
src/main/java/com/main/example/StudentManagement/
├── Main.java                 # Entry point
├── WelcomeFrame.java         # Main welcome page
├── AddStudentFrame.java      # Add student window
├── ViewStudentFrame.java     # View student window
├── RemoveStudentFrame.java   # Remove student window
├── UpdateStudentFrame.java   # Update student window
└── Student.java              # Student entity class

src/main/resources/
└── hibernate.cfg.xml         # Hibernate configuration
```

## Usage

1. Launch the application to see the welcome page
2. Click on any operation button to open the respective window
3. Perform CRUD operations through the GUI
4. Use the "Back" button to return to the welcome page
5. Click "Exit" to close the application


