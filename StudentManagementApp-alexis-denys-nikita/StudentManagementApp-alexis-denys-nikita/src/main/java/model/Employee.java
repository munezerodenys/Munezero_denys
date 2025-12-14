package model;

/**
 * Represents an Employee entity with encapsulated data.
 * This class demonstrates the OOP principle of Encapsulation.
 */
public class Employee {
    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    /**
     * Constructor for creating an Employee object with an ID.
     * Used when retrieving employee data from the database.
     * @param id The unique identifier of the employee.
     * @param name The name of the employee.
     * @param email The email address of the employee.
     * @param phoneNumber The phone number of the employee.
     */
    public Employee(int id, String name, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Constructor for creating a new Employee object without an ID.
     * Used when adding a new employee to the database (ID is auto-generated).
     * @param name The name of the employee.
     * @param email The email address of the employee.
     * @param phoneNumber The phone number of the employee.
     */
    public Employee(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getter and Setter methods for all fields, demonstrating encapsulation

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Provides a string representation of the Employee object.
     * @return A formatted string containing employee details.
     */
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
