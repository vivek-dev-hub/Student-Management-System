package com.sms;

import com.sms.dao.StudentDAO;
import com.sms.db.DatabaseConnection;
import com.sms.model.Student;
import com.sms.util.InputValidator;

import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;

public class StudentManagementApp {

    private static StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("   Java + JDBC + MySQL");
        System.out.println("===========================================");

        try {
            DatabaseConnection.getConnection();
            initializeDatabase();
        } catch (SQLException e) {
            System.out.println("[ERROR] Could not connect to database: " + e.getMessage());
            return;
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputValidator.readInt("  Enter your choice: ");

            try {
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewAllStudents(); break;
                    case 3: viewStudentById(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6: searchByName(); break;
                    case 7: searchByCourse(); break;
                    case 8: filterByStatus(); break;
                    case 9: filterByYear(); break;
                    case 10: viewStatistics(); break;
                    case 0:
                        running = false;
                        System.out.println("\n  Thank you for using Student Management System!");
                        break;
                    default:
                        System.out.println("  [!] Invalid choice. Please try again.");
                }
            } catch (SQLException e) {
                System.out.println("[ERROR] Database error: " + e.getMessage());
            }
        }

        DatabaseConnection.closeConnection();
    }

    private static void printMenu() {
        System.out.println("\n-------------------------------------------");
        System.out.println("  MAIN MENU");
        System.out.println("-------------------------------------------");
        System.out.println("  1.  Add New Student");
        System.out.println("  2.  View All Students");
        System.out.println("  3.  View Student by ID");
        System.out.println("  4.  Update Student");
        System.out.println("  5.  Delete Student");
        System.out.println("  6.  Search by Name");
        System.out.println("  7.  Search by Course/Department");
        System.out.println("  8.  Filter by Status");
        System.out.println("  9.  Filter by Enrollment Year");
        System.out.println("  10. View Statistics");
        System.out.println("  0.  Exit");
        System.out.println("-------------------------------------------");
    }

    // ====== 1. ADD STUDENT ======
    private static void addStudent() throws SQLException {
        System.out.println("\n--- Add New Student ---");

        String roll = InputValidator.readString("  Roll Number: ");

        if (dao.getStudentByRollNumber(roll) != null) {
            System.out.println("  [!] Roll number already exists!");
            return;
        }

        String firstName = InputValidator.readString("  First Name: ");
        String lastName = InputValidator.readString("  Last Name: ");
        String email = InputValidator.readEmail("  Email: ");
        String phone = InputValidator.readPhone("  Phone (optional): ");
        java.sql.Date dob = InputValidator.readDate("  Date of Birth (YYYY-MM-DD): ");
        String gender = InputValidator.readGender("  Gender (MALE/FEMALE/OTHER): ");
        String address = InputValidator.readOptionalString("  Address (optional): ");
        String course = InputValidator.readString("  Course (e.g. B.Tech): ");
        String department = InputValidator.readString("  Department (e.g. Computer Science): ");
        int year = InputValidator.readInt("  Enrollment Year: ");
        double gpa = InputValidator.readDouble("  GPA (0.00 - 4.00): ");
        String status = InputValidator.readStatus("  Status (ACTIVE/INACTIVE/GRADUATED/SUSPENDED): ");

        Student student = new Student(roll, firstName, lastName, email, phone, dob, gender,
                address, course, department, year, gpa, status);

        if (dao.addStudent(student)) {
            System.out.println("  [+] Student added successfully!");
        } else {
            System.out.println("  [-] Failed to add student.");
        }
    }

    // ====== 2. VIEW ALL ======
    private static void viewAllStudents() throws SQLException {
        System.out.println("\n--- All Students ---");
        List<Student> students = dao.getAllStudents();
        printStudentTable(students);
    }

    // ====== 3. VIEW BY ID ======
    private static void viewStudentById() throws SQLException {
        System.out.println("\n--- View Student by Roll Number ---");
        String roll = InputValidator.readString("  Roll Number (e.g. STU001): ");
        Student s = dao.getStudentByRollNumber(roll);

        if (s != null) {
            printStudentDetails(s);
        } else {
            System.out.println("  [!] Student not found.");
        }
    }

    // ====== 4. UPDATE ======
    private static void updateStudent() throws SQLException {
        System.out.println("\n--- Update Student ---");
        String roll = InputValidator.readString("  Roll Number to update (e.g. STU001): ");
        Student s = dao.getStudentByRollNumber(roll);

        if (s == null) {
            System.out.println("  [!] Student not found.");
            return;
        }

        System.out.println("  Current details:");
        printStudentDetails(s);
        System.out.println("  (Press Enter to keep current value)\n");

        String firstName = InputValidator.readOptionalString("  First Name [" + s.getFirstName() + "]: ");
        if (firstName != null) s.setFirstName(firstName);

        String lastName = InputValidator.readOptionalString("  Last Name [" + s.getLastName() + "]: ");
        if (lastName != null) s.setLastName(lastName);

        String email = InputValidator.readOptionalString("  Email [" + s.getEmail() + "]: ");
        if (email != null) s.setEmail(email);

        String phone = InputValidator.readOptionalString("  Phone [" + s.getPhone() + "]: ");
        if (phone != null) s.setPhone(phone);

        String course = InputValidator.readOptionalString("  Course [" + s.getCourse() + "]: ");
        if (course != null) s.setCourse(course);

        String dept = InputValidator.readOptionalString("  Department [" + s.getDepartment() + "]: ");
        if (dept != null) s.setDepartment(dept);

        String gpaStr = InputValidator.readOptionalString("  GPA [" + s.getGpa() + "]: ");
        if (gpaStr != null) s.setGpa(Double.parseDouble(gpaStr));

        String status = InputValidator.readOptionalString("  Status [" + s.getStatus() + "]: ");
        if (status != null) s.setStatus(status.toUpperCase());

        if (dao.updateStudent(s)) {
            System.out.println("  [+] Student updated successfully!");
        } else {
            System.out.println("  [-] Failed to update student.");
        }
    }

    // ====== 5. DELETE ======
    private static void deleteStudent() throws SQLException {
        System.out.println("\n--- Delete Student ---");
        String roll = InputValidator.readString("  Roll Number to delete (e.g. STU001): ");
        Student s = dao.getStudentByRollNumber(roll);

        if (s == null) {
            System.out.println("  [!] Student not found.");
            return;
        }

        System.out.println("  Student: " + s.getFirstName() + " " + s.getLastName() + " (" + s.getRollNumber() + ")");
        System.out.print("  Are you sure? (yes/no): ");
        String confirm = new java.util.Scanner(System.in).nextLine().trim();

        if (confirm.equalsIgnoreCase("yes")) {
            if (dao.deleteStudent(s.getId())) {
                System.out.println("  [+] Student deleted successfully!");
            } else {
                System.out.println("  [-] Failed to delete student.");
            }
        } else {
            System.out.println("  Deletion cancelled.");
        }
    }

    // ====== 6. SEARCH BY NAME ======
    private static void searchByName() throws SQLException {
        System.out.println("\n--- Search by Name ---");
        String name = InputValidator.readString("  Enter name: ");
        List<Student> results = dao.searchByName(name);
        System.out.println("  Found " + results.size() + " result(s):");
        printStudentTable(results);
    }

    // ====== 7. SEARCH BY COURSE ======
    private static void searchByCourse() throws SQLException {
        System.out.println("\n--- Search by Course/Department ---");
        String course = InputValidator.readString("  Enter course or department: ");
        List<Student> results = dao.searchByCourse(course);
        System.out.println("  Found " + results.size() + " result(s):");
        printStudentTable(results);
    }

    // ====== 8. FILTER BY STATUS ======
    private static void filterByStatus() throws SQLException {
        System.out.println("\n--- Filter by Status ---");
        String status = InputValidator.readStatus("  Status (ACTIVE/INACTIVE/GRADUATED/SUSPENDED): ");
        List<Student> results = dao.filterByStatus(status);
        System.out.println("  Found " + results.size() + " student(s):");
        printStudentTable(results);
    }

    // ====== 9. FILTER BY YEAR ======
    private static void filterByYear() throws SQLException {
        System.out.println("\n--- Filter by Enrollment Year ---");
        int year = InputValidator.readInt("  Year: ");
        List<Student> results = dao.filterByYear(year);
        System.out.println("  Found " + results.size() + " student(s):");
        printStudentTable(results);
    }

    // ====== 10. STATISTICS ======
    private static void viewStatistics() throws SQLException {
        System.out.println("\n--- Statistics ---");
        int total = dao.getTotalStudents();
        int active = dao.filterByStatus("ACTIVE").size();
        int graduated = dao.filterByStatus("GRADUATED").size();
        int inactive = dao.filterByStatus("INACTIVE").size();
        int suspended = dao.filterByStatus("SUSPENDED").size();

        System.out.println("  +------------------+--------+");
        System.out.println("  | Metric           | Count  |");
        System.out.println("  +------------------+--------+");
        System.out.printf("  | Total Students   | %6d |%n", total);
        System.out.printf("  | Active           | %6d |%n", active);
        System.out.printf("  | Graduated        | %6d |%n", graduated);
        System.out.printf("  | Inactive         | %6d |%n", inactive);
        System.out.printf("  | Suspended        | %6d |%n", suspended);
        System.out.println("  +------------------+--------+");
    }

    // ====== HELPERS ======
    private static void printStudentTable(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("  No students found.");
            return;
        }
        String line = "+--------+------------+-----------------+-----------------+------------------------------+------------+--------+------------+";
        System.out.println(line);
        System.out.printf("| %-6s | %-10s | %-15s | %-15s | %-28s | %-10s | %-6s | %-10s |%n",
                "Roll", "Gender", "Name", "Course-Dept", "Email", "Phone", "GPA", "Status");
        System.out.println(line);
        for (Student s : students) {
            String courseDept = s.getCourse() + " - " + s.getDepartment();
            if (courseDept.length() > 15) courseDept = courseDept.substring(0, 14) + ".";
            System.out.printf("| %-6s | %-10s | %-15s | %-15s | %-28s | %-10s | %-6.2f | %-10s |%n",
                    s.getRollNumber(), s.getGender(),
                    s.getFirstName() + " " + s.getLastName(),
                    courseDept,
                    s.getEmail(), s.getPhone(), s.getGpa(), s.getStatus());
        }
        System.out.println(line);
        System.out.println("  Total: " + students.size() + " student(s)");
    }

    private static void printStudentDetails(Student s) {
        System.out.println("  +--------------------+---------------------------+");
        System.out.printf("  | %-18s | %-25s |%n", "ID", s.getId());
        System.out.printf("  | %-18s | %-25s |%n", "Roll Number", s.getRollNumber());
        System.out.printf("  | %-18s | %-25s |%n", "Name", s.getFirstName() + " " + s.getLastName());
        System.out.printf("  | %-18s | %-25s |%n", "Email", s.getEmail());
        System.out.printf("  | %-18s | %-25s |%n", "Phone", s.getPhone());
        System.out.printf("  | %-18s | %-25s |%n", "Date of Birth", s.getDateOfBirth());
        System.out.printf("  | %-18s | %-25s |%n", "Gender", s.getGender());
        System.out.printf("  | %-18s | %-25s |%n", "Address", s.getAddress());
        System.out.printf("  | %-18s | %-25s |%n", "Course", s.getCourse());
        System.out.printf("  | %-18s | %-25s |%n", "Department", s.getDepartment());
        System.out.printf("  | %-18s | %-25d |%n", "Enrollment Year", s.getEnrollmentYear());
        System.out.printf("  | %-18s | %-25.2f |%n", "GPA", s.getGpa());
        System.out.printf("  | %-18s | %-25s |%n", "Status", s.getStatus());
        System.out.println("  +--------------------+---------------------------+");
    }

    private static void initializeDatabase() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS students (
                id INT AUTO_INCREMENT PRIMARY KEY,
                roll_number VARCHAR(20) NOT NULL UNIQUE,
                first_name VARCHAR(50) NOT NULL,
                last_name VARCHAR(50) NOT NULL,
                email VARCHAR(100) NOT NULL UNIQUE,
                phone VARCHAR(15),
                date_of_birth DATE,
                gender VARCHAR(10) NOT NULL DEFAULT 'MALE',
                address VARCHAR(255),
                course VARCHAR(100) NOT NULL,
                department VARCHAR(100) NOT NULL,
                enrollment_year INT NOT NULL,
                gpa DECIMAL(3,2) DEFAULT 0.00,
                status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement()) {
            stmt.execute(sql);

            // Insert sample data if empty
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM students");
            if (rs.next() && rs.getInt(1) == 0) {
                String[] inserts = {
                    "INSERT INTO students VALUES (1,'STU001','John','Smith','john.smith@uni.edu','555-0101','2002-03-15','MALE','123 Main St','B.Tech','Computer Science',2023,9.63,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (2,'STU002','Sarah','Johnson','sarah.j@uni.edu','555-0102','2001-07-22','FEMALE','456 Oak Ave','B.Tech','Information Technology',2022,9.80,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (3,'STU003','Mike','Williams','mike.w@uni.edu','555-0103','2002-11-10','MALE','789 Pine Rd','B.Sc','Mathematics',2023,8.63,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (4,'STU004','Emily','Brown','emily.b@uni.edu','555-0104','2001-05-30','FEMALE','321 Elm St','B.Com','Business Admin',2022,9.45,'GRADUATED',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (5,'STU005','David','Davis','david.d@uni.edu','555-0105','2003-01-18','MALE','654 Maple Dr','B.Tech','Electronics',2024,9.18,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (6,'STU006','Lisa','Miller','lisa.m@uni.edu','555-0106','2002-09-25','FEMALE','987 Cedar Ln','B.Tech','Computer Science',2023,8.88,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (7,'STU007','James','Wilson','james.w@uni.edu','555-0107','2001-12-03','MALE','147 Birch Way','M.Sc','Physics',2022,8.33,'INACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (8,'STU008','Emma','Moore','emma.m@uni.edu','555-0108','2003-04-12','FEMALE','258 Walnut St','B.Tech','Mechanical',2024,9.70,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (9,'STU009','Alex','Taylor','alex.t@uni.edu','555-0109','2002-08-08','OTHER','369 Spruce Ave','B.Sc','Chemistry',2023,8.03,'SUSPENDED',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)",
                    "INSERT INTO students VALUES (10,'STU010','Olivia','Anderson','olivia.a@uni.edu','555-0110','2001-06-17','FEMALE','741 Ash Blvd','B.Tech','Computer Science',2022,9.88,'ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)"
                };
                for (String insert : inserts) {
                    stmt.execute(insert);
                }
                System.out.println("[DB] Sample data loaded (10 students).");
            }
        }
    }
}
