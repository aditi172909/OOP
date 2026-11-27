package todoapp;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Task Class - Demonstrates ENCAPSULATION and POLYMORPHISM (OOP Concepts)
 * 
 * This class represents a single to-do task with all its attributes.
 * It is the core model/data class of the application.
 * 
 * OOP Concepts demonstrated:
 * 
 * 1. ENCAPSULATION: All fields (id, title, completed, createdDate, priority)
 *    are declared private. Access is provided only through public getter
 *    and setter methods, protecting the internal state of the object.
 * 
 * 2. POLYMORPHISM (Compile-time / Method Overloading):
 *    Multiple constructors with different parameter lists allow creating
 *    Task objects in different ways.
 * 
 * 3. POLYMORPHISM (Runtime / Method Overriding):
 *    The toString(), equals(), and hashCode() methods from Object class
 *    are overridden to provide Task-specific behavior.
 * 
 * 4. ABSTRACTION: Implements the Displayable interface, fulfilling its
 *    contract by providing concrete implementations of getDisplayText()
 *    and getStatusText().
 * 
 * Also implements Serializable for data persistence (file storage).
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class Task implements Serializable, Displayable {

    // Serial version UID for safe serialization/deserialization
    private static final long serialVersionUID = 1L;

    // ===== Private Fields - ENCAPSULATION =====
    // All fields are private to protect internal state
    private int id;
    private String title;
    private boolean completed;
    private Date createdDate;
    private String priority; // "High", "Medium", or "Low"

    // ===== Constructors - POLYMORPHISM (Compile-time / Overloading) =====

    /**
     * Full constructor with all parameters.
     * Demonstrates Constructor Overloading (Compile-time Polymorphism).
     * 
     * @param id       unique task identifier
     * @param title    task title/description
     * @param priority task priority level ("High", "Medium", "Low")
     */
    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.completed = false;
        this.createdDate = new Date(); // Current date and time
        this.priority = priority;
    }

    /**
     * Simplified constructor with default priority.
     * Demonstrates Constructor Overloading (Compile-time Polymorphism).
     * This constructor delegates to the full constructor using this().
     * 
     * @param id    unique task identifier
     * @param title task title/description
     */
    public Task(int id, String title) {
        this(id, title, "Medium"); // Default priority is Medium
    }

    // ===== Getters and Setters - ENCAPSULATION =====
    // Controlled access to private fields

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    // ===== Business Logic Methods =====

    /**
     * Toggles the completion status of the task.
     * If pending, it becomes completed; if completed, it becomes pending.
     */
    public void toggleCompleted() {
        this.completed = !this.completed;
    }

    /**
     * Returns the creation date formatted as a readable string.
     * @return formatted date string (e.g., "Nov 26, 2026")
     */
    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy");
        return sdf.format(createdDate);
    }

    // ===== Displayable Interface Implementation - ABSTRACTION =====

    /**
     * Implementation of Displayable.getDisplayText().
     * Provides the display representation of the task.
     */
    @Override
    public String getDisplayText() {
        return title + " [" + priority + "]";
    }

    /**
     * Implementation of Displayable.getStatusText().
     * Returns human-readable status.
     */
    @Override
    public String getStatusText() {
        return completed ? "Completed" : "Pending";
    }

    // ===== Overridden Methods - POLYMORPHISM (Runtime / Overriding) =====

    /**
     * Overrides Object.toString() to provide a meaningful string
     * representation of the Task object.
     * Demonstrates Runtime Polymorphism (Method Overriding).
     */
    @Override
    public String toString() {
        return "Task{id=" + id
                + ", title='" + title + "'"
                + ", status=" + getStatusText()
                + ", priority=" + priority
                + ", created=" + getFormattedDate() + "}";
    }

    /**
     * Overrides Object.equals() so tasks are compared by their unique ID.
     * Demonstrates Runtime Polymorphism (Method Overriding).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Task other = (Task) obj;
        return this.id == other.id;
    }

    /**
     * Overrides Object.hashCode() to be consistent with equals().
     * Demonstrates Runtime Polymorphism (Method Overriding).
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

