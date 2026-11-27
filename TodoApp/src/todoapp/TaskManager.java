package todoapp;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TaskManager Class - Demonstrates ENCAPSULATION, ABSTRACTION, and POLYMORPHISM
 * 
 * This class manages all task-related operations (CRUD) and implements
 * the TaskOperations interface.
 * 
 * OOP Concepts demonstrated:
 * 
 * 1. ENCAPSULATION: The internal task list and ID counter are private.
 *    All operations go through controlled public methods.
 * 
 * 2. ABSTRACTION: Implements the TaskOperations interface, providing
 *    concrete behavior for each declared operation.
 * 
 * 3. POLYMORPHISM (Compile-time / Method Overloading):
 *    Multiple addTask() methods with different parameter lists.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class TaskManager implements TaskOperations {

    // Private fields - ENCAPSULATION
    private List<Task> tasks;
    private int nextId;

    /**
     * Constructs a new TaskManager with an empty task list.
     */
    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    /**
     * Loads a previously saved list of tasks into the manager.
     * Recalculates the next available ID from the loaded data.
     * 
     * @param tasks the list of tasks to load
     */
    public void setTasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
        // Find the highest existing ID and set nextId accordingly
        this.nextId = tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    // ===== Method Overloading - POLYMORPHISM (Compile-time) =====

    /**
     * Adds a new task with just a title (default priority: Medium).
     * Demonstrates Method Overloading (Compile-time Polymorphism).
     * 
     * @param title the task title
     * @return the created Task object
     */
    public Task addTask(String title) {
        return addTask(title, "Medium");
    }

    /**
     * Adds a new task with a title and specified priority.
     * Demonstrates Method Overloading (Compile-time Polymorphism).
     * 
     * @param title    the task title
     * @param priority the task priority ("High", "Medium", "Low")
     * @return the created Task object
     */
    public Task addTask(String title, String priority) {
        Task task = new Task(nextId++, title, priority);
        tasks.add(task);
        return task;
    }

    // ===== TaskOperations Interface Implementation - ABSTRACTION =====

    @Override
    public void addTask(Task task) {
        task.setId(nextId++);
        tasks.add(task);
    }

    @Override
    public boolean removeTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    @Override
    public boolean editTask(int id, String newTitle, String newPriority) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setTitle(newTitle);
            task.setPriority(newPriority);
            return true;
        }
        return false;
    }

    @Override
    public boolean toggleTask(int id) {
        Task task = getTaskById(id);
        if (task != null) {
            task.toggleCompleted();
            return true;
        }
        return false;
    }

    @Override
    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks); // Return a copy for safety
    }

    @Override
    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(t -> !t.isCompleted())
                .collect(Collectors.toList());
    }

    @Override
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }

    // ===== Dashboard Statistics =====

    @Override
    public int getTotalCount() {
        return tasks.size();
    }

    @Override
    public int getCompletedCount() {
        return (int) tasks.stream().filter(Task::isCompleted).count();
    }

    @Override
    public int getPendingCount() {
        return (int) tasks.stream().filter(t -> !t.isCompleted()).count();
    }

    @Override
    public double getCompletionPercentage() {
        if (tasks.isEmpty()) return 0.0;
        return (getCompletedCount() * 100.0) / getTotalCount();
    }

    @Override
    public void clearAllTasks() {
        tasks.clear();
        nextId = 1;
    }
}

