import javax.swing.*;

/**
 * Main Application Entry Point
 * Launches the Student Management System application
 */
public class StudentManagementSystem {

    /**
     * Main method to start the application
     */
    public static void main(String[] args) {
        // Set the look and feel to the system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create the application window on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new StudentManagementUI();
        });
    }
}
