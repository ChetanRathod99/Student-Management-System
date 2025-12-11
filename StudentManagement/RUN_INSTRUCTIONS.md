# How to Run the Student Management System

## Prerequisites

1. **Java 11 or higher** - Make sure Java is installed
   ```bash
   java -version
   ```

2. **Maven** - Make sure Maven is installed
   ```bash
   mvn -version
   ```

3. **MySQL Database** - Make sure MySQL is running and create the database:
   ```sql
   CREATE DATABASE student_db;
   ```

4. **Database Credentials** - The project uses:
   - Username: `root`
   - Password: `database@123`
   - Database: `student_db`
   
   If your credentials differ, update `src/main/resources/hibernate.cfg.xml`

## Running the Project

### Method 1: Using Maven (Recommended)

1. **Open terminal/command prompt** in the project directory (`F:\project3`)

2. **Download dependencies and compile:**
   ```bash
   mvn clean compile
   ```

3. **Run the application:**
   ```bash
   mvn exec:java
   ```
   
   Or with the full command:
   ```bash
   mvn exec:java -Dexec.mainClass="com.main.example.StudentManagement.Main"
   ```

### Method 2: Using IDE (Eclipse/IntelliJ IDEA/NetBeans)

1. **Import the project** as a Maven project
2. **Wait for Maven** to download dependencies
3. **Run the `Main.java`** file directly:
   - Right-click on `src/main/java/com/main/example/StudentManagement/Main.java`
   - Select "Run" or "Run As" → "Java Application"

### Method 3: Compile and Run Manually

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Run using Java:**
   ```bash
   java -cp "target/classes;%USERPROFILE%\.m2\repository\*" com.main.example.StudentManagement.Main
   ```
   
   (Note: This method requires all dependencies in classpath)

## Troubleshooting

- **If Maven dependencies fail to download:** Check your internet connection and Maven settings
- **If database connection fails:** 
  - Verify MySQL is running
  - Check database credentials in `hibernate.cfg.xml`
  - Ensure database `student_db` exists
- **If compilation fails:** Ensure Java 11+ is installed and Maven is configured correctly

## First Run

On first run, Hibernate will automatically create the `students` table in your database. The application window will open showing the welcome page with operation buttons.

