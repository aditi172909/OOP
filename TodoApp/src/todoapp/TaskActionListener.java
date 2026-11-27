package todoapp;

/**
 * TaskActionListener Interface - Demonstrates ABSTRACTION (OOP Concept)
 * 
 * Callback interface for handling task-related UI actions.
 * This decouples the TaskPanel (view) from the MainFrame (controller)
 * using the Observer design pattern, promoting loose coupling.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public interface TaskActionListener {

    /** Called when a task's completion checkbox is toggled */
    void onTaskToggle(int taskId);

    /** Called when the user wants to edit a task */
    void onTaskEdit(int taskId);

    /** Called when the user wants to delete a task */
    void onTaskDelete(int taskId);
}

