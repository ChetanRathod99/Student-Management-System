# How to Run Student Management System in Eclipse

## Step-by-Step Guide

### Step 1: Open Eclipse IDE
- Launch Eclipse IDE (Eclipse IDE for Java Developers or Eclipse IDE for Enterprise Java and Web Developers)

### Step 2: Import the Maven Project

**Method A: Import Existing Maven Project**
1. Go to **File** → **Import**
2. Expand **Maven** folder
3. Select **Existing Maven Projects**
4. Click **Next**
5. Click **Browse** and navigate to `F:\project3`
6. Eclipse should detect the `pom.xml` file
7. Make sure the project is checked
8. Click **Finish**

**Method B: Import as General Project (then convert to Maven)**
1. Go to **File** → **Import**
2. Select **General** → **Existing Projects into Workspace**
3. Click **Next**
4. Browse to `F:\project3`
5. Select the project
6. Click **Finish**
7. Right-click project → **Configure** → **Convert to Maven Project**

### Step 3: Wait for Maven to Download Dependencies
- Eclipse will automatically download all dependencies from `pom.xml`
- You'll see progress in the bottom-right corner
- Wait until "Building workspace" completes
- Check the **Problems** tab for any errors

### Step 4: Configure Build Path (if needed)
1. Right-click project → **Properties**
2. Go to **Java Build Path**
3. Ensure **Java 11** or higher is selected under **Libraries**
4. If not, add your JDK:
   - Click **Add Library** → **JRE System Library** → **Next**
   - Select **Workspace default JRE** or **Installed JREs**
   - Click **Finish**

### Step 5: Run the Application

**Method 1: Run Main Class Directly**
1. Navigate to: `src/main/java/com/main/example/StudentManagement/Main.java`
2. Right-click on `Main.java`
3. Select **Run As** → **Java Application**
4. The Swing GUI window will open!

**Method 2: Create Run Configuration**
1. Right-click on `Main.java`
2. Select **Run As** → **Run Configurations...**
3. Double-click **Java Application** (creates new configuration)
4. Name: "Student Management System"
5. Main class: `com.main.example.StudentManagement.Main`
6. Click **Run**

**Method 3: Using Maven Run**
1. Right-click project → **Run As** → **Maven build...**
2. Goals: `clean compile exec:java`
3. Click **Run**

### Step 6: Verify Database Connection
- Make sure MySQL is running
- Database `student_db` exists
- Credentials in `src/main/resources/hibernate.cfg.xml` are correct

## Troubleshooting

### Issue: "Project is not a Maven project"
**Solution:**
- Right-click project → **Configure** → **Convert to Maven Project**

### Issue: "Build path errors" or "Missing dependencies"
**Solution:**
1. Right-click project → **Maven** → **Update Project...**
2. Check **Force Update of Snapshots/Releases**
3. Click **OK**

### Issue: "Java version mismatch"
**Solution:**
1. Right-click project → **Properties**
2. **Java Compiler** → Set to **11** or higher
3. **Java Build Path** → Ensure correct JRE

### Issue: "Cannot find Main class"
**Solution:**
1. Right-click project → **Properties**
2. **Java Build Path** → **Source** tab
3. Ensure `src/main/java` is included
4. Click **Apply and Close**
5. **Project** → **Clean** → Clean the project

### Issue: "Hibernate configuration not found"
**Solution:**
- Ensure `hibernate.cfg.xml` is in `src/main/resources/`
- If not, create the folder structure and move the file

## Project Structure in Eclipse

After import, you should see:
```
StudentManagement (project)
├── src/main/java
│   └── com.main.example.StudentManagement
│       ├── Main.java
│       ├── WelcomeFrame.java
│       ├── AddStudentFrame.java
│       ├── ViewStudentFrame.java
│       ├── RemoveStudentFrame.java
│       ├── UpdateStudentFrame.java
│       └── Student.java
├── src/main/resources
│   └── hibernate.cfg.xml
├── JRE System Library
├── Maven Dependencies
│   ├── hibernate-core
│   ├── mysql-connector-j
│   └── jakarta.persistence-api
└── pom.xml
```

## Quick Run Shortcut

Once set up, you can:
1. Open `Main.java`
2. Press **Ctrl + F11** (Run)
3. Or click the **Run** button (green play icon) in toolbar

## Expected Output

When you run successfully:
- A Swing window opens with title "Student Management System - Welcome"
- Blue header with "STUDENT MANAGEMENT SYSTEM"
- Five buttons: Add Student, View Student, Remove Student, Update Student, Exit
- You can click any button to open the respective operation window

