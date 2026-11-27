package todoapp;

import javax.swing.*;

/**
 * Main Class - Application Entry Point
 * 
 * This is the starting point of the To-Do List application.
 * It uses SwingUtilities.invokeLater() to ensure the GUI is created
 * on the Event Dispatch Thread (EDT), which is the correct way
 * to initialize Swing applications for thread safety.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class Main {

    /**
     * Application entry point.
     * Creates and displays the MainFrame on the Event Dispatch Thread.
     * 
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // SwingUtilities.invokeLater() ensures the GUI is built on the EDT
        SwingUtilities.invokeLater(() -> {
            try {
                // Set cross-platform Look and Feel for consistent appearance
                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Could not set Look and Feel: "
                        + e.getMessage());
            }

            // Create and show the main application window
            MainFrame frame = new MainFrame();
            frame.setVisible(true);

            System.out.println("============================================");
            System.out.println("  My Tasks - To-Do List Application");
            System.out.println("  Developed by Dhananjay Subhash Palekar");
            System.out.println("  Roll No: IT2265 | Division: B");
            System.out.println("============================================");
        });
    }
}

