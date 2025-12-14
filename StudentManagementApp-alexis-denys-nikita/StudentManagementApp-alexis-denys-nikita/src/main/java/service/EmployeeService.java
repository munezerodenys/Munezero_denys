package service;

import model.Employee;

import java.sql.SQLException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Provides business logic and validation for Employee operations.
 * This class acts as an intermediary between the UI and DAO layers,
 * ensuring data integrity and encapsulating business rules.
 * It uses regular expressions for input validation.
 */
public class EmployeeService {
    private EmployeeDAO employeeDAO;

    // Regex patterns for validation
    private static final String NAME_REGEX = "^[a-zA-Z\\s'-]+$";
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    private static final String PHONE_REGEX = "^\\(?([0-9]{3})\\)?[-.\\s]?([0-9]{3})[-.\\s]?([0-9]{4})$";

    /**
     * Constructs an EmployeeService with a given EmployeeDAO.
     * @param employeeDAO The DAO implementation to be used for database operations.
     */
    public EmployeeService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    /**
     * Validates an employee's name using a regular expression.
     * @param name The name to validate.
     * @return true if the name is valid, false otherwise.
     */
    private boolean validateName(String name) {
        Pattern pattern = Pattern.compile(NAME_REGEX);
        Matcher matcher = pattern.matcher(name);
        return matcher.matches();
    }

    /**
     * Validates an employee's email using a regular expression.
     * @param email The email to validate.
     * @return true if the email is valid, false otherwise.
     */
    private boolean validateEmail(String email) {
        Pattern pattern = Pattern.compile(EMAIL_REGEX);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    /**
     * Validates an employee's phone number using a regular expression.
     * @param phoneNumber The phone number to validate.
     * @return true if the phone number is valid, false otherwise.
     */
    private boolean validatePhoneNumber(String phoneNumber) {
        Pattern pattern = Pattern.compile(PHONE_REGEX);
        Matcher matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }

    /**
     * Validates all fields of an Employee object.
     * @param employee The Employee object to validate.
     * @throws IllegalArgumentException If any of the employee fields are invalid.
     */
    private void validateEmployee(Employee employee) throws IllegalArgumentException {
        if (!validateName(employee.getName())) {
            throw new IllegalArgumentException("Invalid Name. Please use only alphabets, spaces, hyphens, and apostrophes.");
        }
        if (!validateEmail(employee.getEmail())) {
            throw new IllegalArgumentException("Invalid Email. Please enter a valid email address.");
        }
        if (!validatePhoneNumber(employee.getPhoneNumber())) {
            throw new IllegalArgumentException("Invalid Phone Number. Please enter a valid 10-digit phone number.");
        }
    }

    /**
     * Adds a new employee after validating its fields.
     * @param employee The Employee object to be added.
     * @throws SQLException If a database access error occurs.
     * @throws IllegalArgumentException If the employee data is invalid.
     */
    public void addEmployee(Employee employee) throws SQLException, IllegalArgumentException {
        validateEmployee(employee);
        employeeDAO.addEmployee(employee);
    }

    /**
     * Retrieves all employees from the database.
     * @return A List of Employee objects.
     * @throws SQLException If a database access error occurs.
     */
    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.getAllEmployees();
    }

    /**
     * Updates an existing employee after validating its fields.
     * @param employee The Employee object with updated information.
     * @throws SQLException If a database access error occurs.
     * @throws IllegalArgumentException If the employee data is invalid.
     */
    public void updateEmployee(Employee employee) throws SQLException, IllegalArgumentException {
        validateEmployee(employee);
        employeeDAO.updateEmployee(employee);
    }

    /**
     * Deletes an employee by their ID.
     * @param id The ID of the employee to be deleted.
     * @throws SQLException If a database access error occurs.
     */
    public void deleteEmployee(int id) throws SQLException {
        employeeDAO.deleteEmployee(id);
    }

    /**
     * Retrieves an employee by their ID.
     * @param id The ID of the employee to retrieve.
     * @return The Employee object if found, null otherwise.
     * @throws SQLException If a database access error occurs.
     */
    public Employee getEmployeeById(int id) throws SQLException {
        return employeeDAO.getEmployeeById(id);
    }
}
