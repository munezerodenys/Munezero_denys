package service;

import model.Employee;

import java.util.List;
import java.sql.SQLException;

/**
 * Interface for Data Access Object (DAO) operations for the Employee entity.
 * This interface defines the contract for CRUD (Create, Read, Update, Delete)
 * operations, promoting abstraction and a clear separation of concerns.
 * It demonstrates the OOP principle of Abstraction.
 */
public interface EmployeeDAO {
    /**
     * Adds a new employee to the database.
     * @param employee The Employee object to be added.
     * @throws SQLException If a database access error occurs.
     */
    void addEmployee(Employee employee) throws SQLException;

    /**
     * Retrieves a list of all employees from the database.
     * @return A List of Employee objects.
     * @throws SQLException If a database access error occurs.
     */
    List<Employee> getAllEmployees() throws SQLException;

    /**
     * Updates an existing employee's information in the database.
     * @param employee The Employee object with updated information.
     * @throws SQLException If a database access error occurs.
     */
    void updateEmployee(Employee employee) throws SQLException;

    /**
     * Deletes an employee from the database based on their ID.
     * @param id The ID of the employee to be deleted.
     * @throws SQLException If a database access error occurs.
     */
    void deleteEmployee(int id) throws SQLException;

    /**
     * Retrieves an employee from the database based on their ID.
     * @param id The ID of the employee to retrieve.
     * @return The Employee object if found, null otherwise.
     * @throws SQLException If a database access error occurs.
     */
    Employee getEmployeeById(int id) throws SQLException;
}
