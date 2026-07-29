package com.sms.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // ====== MySQL Config (uncomment for MySQL) ======
    // private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    // private static final String USER = "root";
    // private static final String PASSWORD = "your_password";

    // ====== H2 In-Memory Config (for testing without MySQL) ======
    private static final String URL = "jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.h2.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL/H2 Driver not found!", e);
            }
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("[DB] Connected to database successfully.");
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
