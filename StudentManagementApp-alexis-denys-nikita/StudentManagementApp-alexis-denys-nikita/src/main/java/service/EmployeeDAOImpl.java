package service;

import db.DatabaseConnection;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of the {@link EmployeeDAO} interface.
 * This class handles database interactions for the {@link Employee} entity
 * using JDBC {@link PreparedStatement}s to perform CRUD operations.
 * It demonstrates the separation of concerns by isolating database logic.
 */
public class EmployeeDAOImpl implements EmployeeDAO {

    /**
     * Inserts a new employee record into the database.
     * @param employee The {@link Employee} object containing the data to be added.
     * @throws SQLException If a database access error occurs.
     */
    @Override
    public void addEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees (name, email, phone_number) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, employee.getName());
            preparedStatement.setString(2, employee.getEmail());
            preparedStatement.setString(3, employee.getPhoneNumber());
            preparedStatement.executeUpdate();
        } // Connection and PreparedStatement are automatically closed by try-with-resources
    }

    /**
     * Retrieves all employee records from the database.
     * @return A {@link List} of {@link Employee} objects.
     * @throws SQLException If a database access error occurs.
     */
    @Override
    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                Employee employee = new Employee(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone_number")
                );
                employees.add(employee);
            }
        }
        return employees;
    }

    /**
     * Updates an existing employee record in the database.
     * The employee is identified by their ID.
     * @param employee The {@link Employee} object with updated data.
     * @throws SQLException If a database access error occurs.
     */
    @Override
    public void updateEmployee(Employee employee) throws SQLException {
        String sql = "UPDATE employees SET name = ?, email = ?, phone_number = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, employee.getName());
            preparedStatement.setString(2, employee.getEmail());
            preparedStatement.setString(3, employee.getPhoneNumber());
            preparedStatement.setInt(4, employee.getId());
            preparedStatement.executeUpdate();
        }
    }

    /**
     * Deletes an employee record from the database.
     * The employee is identified by their ID.
     * @param id The ID of the employee to be deleted.
     * @throws SQLException If a database access error occurs.
     */
    @Override
    public void deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    /**
     * Retrieves a single employee record by its ID.
     * @param id The ID of the employee to retrieve.
     * @return The {@link Employee} object if found, otherwise null.
     * @throws SQLException If a database access error occurs.
     */
    @Override
    public Employee getEmployeeById(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Employee(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("email"),
                            resultSet.getString("phone_number")
                    );
                }
            }
        }
        return null;
    }
}
