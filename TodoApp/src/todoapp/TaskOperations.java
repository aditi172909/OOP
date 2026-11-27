package todoapp;

import java.util.List;

/**
 * TaskOperations Interface - Demonstrates ABSTRACTION (OOP Concept)
 * 
 * Defines the contract for all task management operations.
 * Any class that manages tasks must implement these methods,
 * separating the "what" (interface) from the "how" (implementation).
 * 
 * OOP Concept: Abstraction - The interface declares methods without
 * providing implementation details. The implementing class (TaskManager)
 * provides the concrete behavior.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public interface TaskOperations {

    /** Add a task object to the manager */
    void addTask(Task task);

    /** Remove a task by its unique ID */
    boolean removeTask(int id);

    /** Edit a task's title and priority */
    boolean editTask(int id, String newTitle, String newPriority);

    /** Toggle a task's completion status */
    boolean toggleTask(int id);

    /** Find and return a task by its ID */
    Task getTaskById(int id);

    /** Get all tasks */
    List<Task> getAllTasks();

    /** Get only pending (incomplete) tasks */
    List<Task> getPendingTasks();

    /** Get only completed tasks */
    List<Task> getCompletedTasks();

    /** Get the total number of tasks */
    int getTotalCount();

    /** Get the number of completed tasks */
    int getCompletedCount();

    /** Get the number of pending tasks */
    int getPendingCount();

    /** Get the completion percentage (0–100) */
    double getCompletionPercentage();

    /** Remove all tasks */
    void clearAllTasks();
}

