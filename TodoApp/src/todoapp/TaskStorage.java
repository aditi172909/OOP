package todoapp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * TaskStorage Class - Handles Data Persistence using Java Serialization
 * 
 * This class provides static utility methods to save and load tasks
 * from a binary file using ObjectOutputStream and ObjectInputStream.
 * 
 * Key Features:
 * - Saves tasks to a local file (data/tasks.dat)
 * - Loads tasks from the file on application startup
 * - Creates the data directory automatically if it doesn't exist
 * - Handles all I/O exceptions gracefully
 * 
 * Demonstrates:
 * - File handling in Java (FileInputStream, FileOutputStream)
 * - Object serialization and deserialization
 * - Exception handling (try-with-resources, IOException, ClassNotFoundException)
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class TaskStorage {

    // File path constants
    private static final String DATA_DIR = "data";
    private static final String FILE_NAME = "tasks.dat";

    /**
     * Saves the entire task list to a file using Java Object Serialization.
     * Creates the data directory if it does not already exist.
     * 
     * @param tasks the list of Task objects to save
     */
    public static void saveTasks(List<Task> tasks) {
        try {
            // Ensure the data directory exists
            File dir = new File(DATA_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File file = new File(dir, FILE_NAME);

            // try-with-resources ensures the stream is closed automatically
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(file))) {
                oos.writeObject(new ArrayList<>(tasks));
                System.out.println("[TaskStorage] Tasks saved successfully. ("
                        + tasks.size() + " tasks)");
            }
        } catch (IOException e) {
            System.err.println("[TaskStorage] Error saving tasks: " + e.getMessage());
        }
    }

    /**
     * Loads the task list from the saved file using Java Object Deserialization.
     * Returns an empty list if no saved data is found or if an error occurs.
     * 
     * @return the list of saved Task objects, or an empty list
     */
    @SuppressWarnings("unchecked")
    public static List<Task> loadTasks() {
        File file = new File(DATA_DIR, FILE_NAME);

        // If no saved file exists, return an empty list
        if (!file.exists()) {
            System.out.println("[TaskStorage] No saved tasks found. Starting fresh.");
            return new ArrayList<>();
        }

        // try-with-resources for safe deserialization
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            List<Task> tasks = (List<Task>) ois.readObject();
            System.out.println("[TaskStorage] Tasks loaded successfully. ("
                    + tasks.size() + " tasks)");
            return tasks;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[TaskStorage] Error loading tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}

