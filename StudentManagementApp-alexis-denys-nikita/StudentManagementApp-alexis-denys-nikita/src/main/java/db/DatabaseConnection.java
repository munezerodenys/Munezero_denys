package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages the database connection for the Employee Management System.
 * This class provides static methods to establish and close database connections,
 * centralizing connection management and abstracting JDBC details.
 */
public class DatabaseConnection {
    // Database URL, username, and password constants
    private static final String URL = "jdbc:mysql://localhost:3306/employeemanagement";
    private static final String USER = "root"; // Replace with your MySQL username
    private static final String PASSWORD = ""; // Replace with your MySQL password

    /**
     * Establishes a connection to the MySQL database.
     * @return A Connection object to the database.
     * @throws SQLException If a database access error occurs or the URL is null.
     */
    public static Connection getConnection() throws SQLException {
        // Register the JDBC driver (optional for modern JDBC versions)
        // Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Closes the provided database connection if it is not null.
     * Handles SQLException silently to prevent application crashes during cleanup.
     * @param connection The Connection object to be closed.
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
