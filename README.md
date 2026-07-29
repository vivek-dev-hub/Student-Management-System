# Student Management System

## Tech Stack
- **Language:** Java (JDK 17+)
- **Database:** MySQL (with H2 for testing)
- **Connectivity:** JDBC
- **Architecture:** DAO Pattern

## Features
- **CRUD Operations** - Create, Read, Update, Delete student records
- **Search** - Search by name, course, or department
- **Filter** - Filter by status (Active/Inactive/Graduated/Suspended) or enrollment year
- **Input Validation** - Email format, GPA range, required fields
- **Statistics** - View total students and status breakdown
- **Auto-Setup** - H2 in-memory DB with sample data (no MySQL needed to run)

## How to Run

### Option 1: Quick Run (H2 - No MySQL needed)
```
Double-click run.bat
```

### Option 2: With MySQL
1. Install MySQL
2. Run `schema.sql` in MySQL Workbench
3. Edit `DatabaseConnection.java` to use MySQL config
4. Compile and run

### Option 3: VS Code
```
javac -cp "lib/*;src" -d bin src/com/sms/**/*.java src/com/sms/*.java
java -cp "bin;lib/*" com.sms.StudentManagementApp
```

## Project Structure
```
student-management/
├── schema.sql              # MySQL database script
├── run.bat                 # One-click build & run
├── README.md
├── lib/                    # JDBC drivers (auto-downloaded)
└── src/
    └── com/sms/
        ├── StudentManagementApp.java   # Main entry point
        ├── model/
        │   └── Student.java            # Student data model
        ├── dao/
        │   └── StudentDAO.java         # Database operations (CRUD)
        ├── db/
        │   └── DatabaseConnection.java # JDBC connection manager
        └── util/
            └── InputValidator.java     # Input validation utilities
```

## Menu Options
```
1.  Add New Student
2.  View All Students
3.  View Student by ID
4.  Update Student
5.  Delete Student
6.  Search by Name
7.  Search by Course/Department
8.  Filter by Status
9.  Filter by Enrollment Year
10. View Statistics
0.  Exit
```
