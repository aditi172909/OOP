package todoapp;

/**
 * Displayable Interface - Demonstrates ABSTRACTION (OOP Concept)
 * 
 * This interface defines a contract that any displayable entity must follow.
 * It enforces that implementing classes provide methods for displaying
 * their text representation and status information.
 * 
 * OOP Concept: Abstraction - Hiding implementation details and showing
 * only the essential features of an object through interfaces.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public interface Displayable {

    /**
     * Returns the display text representation of this entity.
     * @return formatted display text string
     */
    String getDisplayText();

    /**
     * Returns the current status text of this entity.
     * @return formatted status text string
     */
    String getStatusText();
}

