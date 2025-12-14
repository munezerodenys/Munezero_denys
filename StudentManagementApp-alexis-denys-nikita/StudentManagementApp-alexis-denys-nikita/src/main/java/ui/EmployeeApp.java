package ui;

import service.EmployeeDAOImpl;
import service.EmployeeService;

import javax.swing.*;

/**
 * The main entry point for the Employee Management System application.
 * This class initializes the {@link EmployeeDAOImpl} and {@link EmployeeService},
 * and then creates and displays the {@link MainFrame} on the Event Dispatch Thread (EDT).
 */
public class EmployeeApp {
    /**
     * The main method that launches the application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Ensure the UI updates are on the Event Dispatch Thread for thread safety in Swing.
        SwingUtilities.invokeLater(() -> {
            // Initialize the DAO and Service layers
            EmployeeDAOImpl employeeDAO = new EmployeeDAOImpl();
            EmployeeService employeeService = new EmployeeService(employeeDAO);
            
            // Create and make visible the main application frame
            MainFrame mainFrame = new MainFrame(employeeService);
            mainFrame.setVisible(true);
        });
    }
}
