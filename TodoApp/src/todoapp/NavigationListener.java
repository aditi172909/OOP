package todoapp;

/**
 * NavigationListener Interface - Demonstrates ABSTRACTION (OOP Concept)
 * 
 * Callback interface for handling sidebar navigation events.
 * Decouples the SidebarPanel from the MainFrame, allowing
 * the sidebar to notify the main window of category changes
 * without depending on its concrete type.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public interface NavigationListener {

    /**
     * Called when the user selects a task category in the sidebar.
     * @param category the selected category: "All", "Pending", or "Completed"
     */
    void onCategorySelected(String category);
}

