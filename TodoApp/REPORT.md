# Project Report: To-Do List Application Using Java Swing

---

## Title Page

| | |
|---|---|
| **Project Title** | To-Do List Desktop Application Using Java Swing |
| **Student Name** | Dhananjay Subhash Palekar |
| **Roll Number** | IT2265 |
| **Division** | B |
| **College** | Zeal College of Engineering and Research, Narhe, Pune |
| **Academic Year** | 2026–27 |
| **Subject** | Object-Oriented Programming |
| **Activity** | CIE-2 Activity-6 |

---

## 1. Problem Statement

Design and develop a fully functional **To-Do List Desktop Application** using Java Swing and AWT that allows users to create, manage, edit, delete, and track tasks. The application must demonstrate core Object-Oriented Programming concepts including **Encapsulation**, **Inheritance**, **Polymorphism**, and **Abstraction**, while providing a modern, professional user interface with data persistence.

---

## 2. Objectives

1. Build a complete, functional desktop application using Java Swing and AWT.
2. Implement CRUD (Create, Read, Update, Delete) operations for task management.
3. Demonstrate all four pillars of Object-Oriented Programming.
4. Create a modern dark-themed user interface with professional styling.
5. Implement data persistence using Java Serialization.
6. Use multiple layout managers (BorderLayout, FlowLayout, BoxLayout, GridBagLayout).
7. Implement event handling using ActionListener, MouseListener, FocusListener, and WindowListener.
8. Provide task filtering, dashboard statistics, and priority management.

---

## 3. Software and Hardware Requirements

### Software Requirements

| Component | Specification |
|-----------|---------------|
| Operating System | Windows 10/11, macOS, or Linux |
| Programming Language | Java SE |
| JDK Version | JDK 17 or above (JDK 27 tested) |
| GUI Framework | Java Swing + AWT |
| IDE | VS Code / IntelliJ IDEA / Eclipse / NetBeans |
| Build Tool | javac (command-line compiler) |

### Hardware Requirements

| Component | Minimum Specification |
|-----------|----------------------|
| Processor | Intel i3 / AMD equivalent or higher |
| RAM | 4 GB or more |
| Storage | 100 MB free space |
| Display | 1280 × 720 resolution or higher |

---

## 4. Technologies Used

| Technology | Purpose |
|------------|---------|
| **Java SE** | Core programming language |
| **Java Swing** | GUI framework (JFrame, JPanel, JButton, JTextField, JComboBox, JScrollPane, JOptionPane, JLabel) |
| **Java AWT** | Graphics, colours, fonts, cursors, dimensions, event listeners (Graphics2D, Color, Font, Cursor) |
| **BorderLayout** | Main frame layout (header, sidebar, content, footer) |
| **FlowLayout** | Footer layout, button groups |
| **BoxLayout** | Vertical lists (sidebar items, task list, dashboard stats) |
| **GridBagLayout** | Edit task dialog layout |
| **ActionListener** | Button clicks, Enter key in text field |
| **MouseListener** | Custom checkbox toggle, hover effects |
| **FocusListener** | Input field placeholder text |
| **WindowListener** | Auto-save on application close |
| **Java Serialization** | ObjectOutputStream / ObjectInputStream for data persistence |

---

## 5. System Design

### 5.1 Architecture Overview

The application follows the **Model-View-Controller (MVC)** pattern:

- **Model:** `Task.java`, `TaskManager.java`, `TaskStorage.java`
- **View:** `MainFrame.java`, `SidebarPanel.java`, `DashboardPanel.java`, `TaskPanel.java`
- **Controller:** `MainFrame.java` (coordinates events between view and model)

### 5.2 Application Layout

```
┌───────────────────── HEADER ──────────────────────┐
│  My Tasks           Stay organized, stay productive│
│                                    Nov 26, 2026    │
├──────────┬────────────────────────────────────────┤
│ SIDEBAR  │         MAIN CONTENT                    │
│          │                                         │
│ All Tasks│  Welcome! Manage your tasks below.      │
│ Pending  │                                         │
│ Completed│  [Task Input Field] [Priority] [+ Add]  │
│          │                                         │
│ ──────── │  ┌─ Task Card ─────────────────────┐   │
│ Dashboard│  │ ☐ Task Title       HIGH  Edit Del│   │
│ Total: 5 │  │   Created: Nov 26, 2026          │   │
│ Done:  2 │  └──────────────────────────────────┘   │
│ Pend:  3 │  ┌─ Task Card ─────────────────────┐   │
│ ████ 40% │  │ ☑ Task Title       LOW  Edit Del │   │
│          │  └──────────────────────────────────┘   │
├──────────┴────────────────────────────────────────┤
│        FOOTER: Developed by Dhananjay...           │
└───────────────────────────────────────────────────┘
```

### 5.3 Class Diagram

```
                    «interface»
                   Displayable
                   ┌──────────┐
                   │getDisplay│
                   │getStatus │
                   └────┬─────┘
                        │ implements
       «interface»      │
      TaskOperations     │
      ┌──────────┐       │
      │addTask   │       │
      │removeTask│       │
      │editTask  │       │
      │toggleTask│       │
      └────┬─────┘       │
           │ implements  │
           ▼             ▼
     TaskManager ◆──── Task ──── Serializable
     ┌──────────┐  ┌──────────┐
     │tasks:List│  │id:int    │
     │nextId:int│  │title:Str │
     │addTask() │  │completed │
     │removeTask│  │priority  │
     │editTask()│  │createdDt │
     └──────────┘  └──────────┘
           │
     TaskStorage
     ┌──────────┐
     │saveTasks │
     │loadTasks │
     └──────────┘

  «interface»          «interface»
  TaskActionListener    NavigationListener
  ┌────────────┐       ┌──────────────┐
  │onToggle    │       │onCategory    │
  │onEdit      │       │Selected      │
  │onDelete    │       └──────┬───────┘
  └─────┬──────┘              │
        │ implements          │ implements
        ▼                     ▼
     MainFrame (JFrame) ◄──── SidebarPanel (JPanel)
     ┌──────────────┐        ┌──────────────┐
     │taskManager   │        │navButtons    │
     │sidebarPanel  │        │dashboardPanel│
     │taskListPanel │        │activeCategory│
     │inputField    │        └──────────────┘
     │refreshUI()   │
     │addTask()     │   DashboardPanel (JPanel)
     │clearAllTasks │   ┌──────────────┐
     └──────────────┘   │totalLabel    │
           ▲            │completedLabel│
           │ callback   │pendingLabel  │
     TaskPanel (JPanel) │updateStats() │
     ┌──────────────┐   └──────────────┘
     │task:Task     │
     │listener      │   UIConstants
     │checkBox      │   ┌──────────────┐
     │editBtn       │   │BG_PRIMARY    │
     │deleteBtn     │   │ACCENT, fonts │
     └──────────────┘   └──────────────┘
```

---

## 6. Class Descriptions

### 6.1 `Main.java` – Application Entry Point
- Contains the `main()` method.
- Uses `SwingUtilities.invokeLater()` to ensure the GUI is built on the Event Dispatch Thread (EDT).
- Sets the cross-platform Look and Feel.
- Creates and displays the `MainFrame`.

### 6.2 `Displayable.java` – Interface (Abstraction)
- Defines `getDisplayText()` and `getStatusText()` methods.
- Demonstrates **Abstraction**: any displayable entity must implement these methods.
- Implemented by `Task`.

### 6.3 `Task.java` – Task Model
- Core data class representing a single to-do task.
- **Encapsulation**: private fields (`id`, `title`, `completed`, `createdDate`, `priority`) with public getters/setters.
- **Polymorphism (Compile-time)**: Two overloaded constructors — `Task(id, title)` and `Task(id, title, priority)`.
- **Polymorphism (Runtime)**: Overrides `toString()`, `equals()`, `hashCode()` from `Object`.
- Implements `Serializable` for file persistence and `Displayable` for UI display.

### 6.4 `TaskOperations.java` – Interface (Abstraction)
- Defines the contract for all CRUD operations on tasks.
- Methods include `addTask`, `removeTask`, `editTask`, `toggleTask`, filtering, and statistics.
- Implemented by `TaskManager`.

### 6.5 `TaskActionListener.java` – Callback Interface (Abstraction)
- Defines `onTaskToggle()`, `onTaskEdit()`, `onTaskDelete()` methods.
- Decouples `TaskPanel` (view) from `MainFrame` (controller) using the Observer pattern.
- Implemented by `MainFrame`.

### 6.6 `NavigationListener.java` – Callback Interface (Abstraction)
- Defines `onCategorySelected(String category)` method.
- Decouples `SidebarPanel` from `MainFrame`.
- Implemented by `MainFrame`.

### 6.7 `TaskManager.java` – Task Management Service
- Manages an internal `ArrayList<Task>` and an auto-incrementing ID counter.
- **Abstraction**: Implements `TaskOperations` interface.
- **Polymorphism (Compile-time)**: Overloaded `addTask(String)` and `addTask(String, String)` methods.
- **Encapsulation**: Private task list accessed only through interface methods.
- Provides filtering methods: `getAllTasks()`, `getPendingTasks()`, `getCompletedTasks()`.
- Provides dashboard statistics: `getTotalCount()`, `getCompletedCount()`, `getPendingCount()`, `getCompletionPercentage()`.

### 6.8 `TaskStorage.java` – Data Persistence
- Static utility class for saving and loading tasks using Java Object Serialization.
- `saveTasks()`: Writes the task list to `data/tasks.dat` using `ObjectOutputStream`.
- `loadTasks()`: Reads the task list from `data/tasks.dat` using `ObjectInputStream`.
- Creates the `data/` directory automatically if it doesn't exist.
- Handles `IOException` and `ClassNotFoundException` gracefully.

### 6.9 `UIConstants.java` – UI Styling Constants
- Centralizes all colour, font, and dimension constants.
- Dark theme colours: deep navy background, purple accent, green for success, red for danger.
- Fonts: Segoe UI in various weights and sizes.
- Utility method `getPriorityColor()` returns the colour for a given priority level.
- Private constructor prevents instantiation (utility class pattern).

### 6.10 `MainFrame.java` – Main Application Window
- Extends `JFrame`; implements `TaskActionListener` and `NavigationListener`.
- Uses **BorderLayout** for the overall structure: NORTH (header), WEST (sidebar), CENTER (content), SOUTH (footer).
- Assembles header, sidebar, task input area, scrollable task list, and footer.
- Handles all event coordination: add, edit, delete, toggle, filter, clear all.
- `refreshUI()`: Central method that rebuilds the task list, updates the dashboard, and auto-saves.
- Custom styled components: rounded buttons, modern scrollbar, placeholder text field.
- Uses **GridBagLayout** in the edit dialog.
- **WindowListener**: Auto-saves tasks when the application window is closed.

### 6.11 `SidebarPanel.java` – Navigation Sidebar
- Extends `JPanel`; uses **BoxLayout** for vertical arrangement.
- Displays category navigation buttons: All Tasks, Pending, Completed.
- Custom-painted navigation buttons with active/hover states using `Graphics2D`.
- Embeds `DashboardPanel` for statistics display.
- Uses `NavigationListener` callback to notify `MainFrame` of category changes.

### 6.12 `DashboardPanel.java` – Statistics Dashboard
- Extends `JPanel`; displays task statistics as a rounded card.
- Shows Total, Completed, and Pending counts with colour-coded values.
- Custom progress bar drawn with `Graphics2D`.
- `updateStats()` method refreshes all displayed values.
- Overrides `paintComponent()` for rounded card background.

### 6.13 `TaskPanel.java` – Individual Task Card
- Extends `JPanel`; renders a single task as a styled card.
- Uses **BorderLayout** for layout: WEST (checkbox), CENTER (title+date), EAST (priority+buttons).
- Custom-painted checkbox using `Graphics2D` with green fill and white checkmark.
- Colour-coded priority badge with semi-transparent background.
- Edit and Delete action buttons with hover/press effects.
- **MouseListener** (AWT) for checkbox toggle.
- **ActionListener** for edit and delete buttons.
- Uses `TaskActionListener` callback to communicate with `MainFrame`.

---

## 7. OOP Concepts Implemented

### 7.1 Encapsulation

**Definition**: Wrapping data (fields) and methods together, hiding internal state and requiring all interaction through public methods.

**Implementation in this project**:
- `Task.java`: All fields (`id`, `title`, `completed`, `createdDate`, `priority`) are declared `private`. Access is provided only through public getter and setter methods.
- `TaskManager.java`: The internal `List<Task>` and `nextId` counter are private. Task manipulation happens only through public methods like `addTask()`, `removeTask()`, etc.

```java
// Task.java - Encapsulation example
private int id;
private String title;
private boolean completed;

public int getId() { return id; }
public void setId(int id) { this.id = id; }
public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
```

### 7.2 Inheritance

**Definition**: A mechanism where a new class derives from an existing class, inheriting its fields and methods.

**Implementation in this project**:
- `MainFrame extends JFrame` — inherits window management from Swing's JFrame.
- `SidebarPanel extends JPanel` — inherits panel functionality from JPanel.
- `DashboardPanel extends JPanel` — inherits panel functionality from JPanel.
- `TaskPanel extends JPanel` — inherits panel functionality from JPanel.
- `Task implements Serializable` — inherits serialization capability.

```java
// MainFrame.java - Inheritance example
public class MainFrame extends JFrame
        implements TaskActionListener, NavigationListener {
    // Inherits setTitle(), setSize(), add(), setVisible() etc. from JFrame
}
```

### 7.3 Polymorphism

**Definition**: The ability of an object to take many forms — through method overloading (compile-time) or method overriding (runtime).

**Implementation in this project**:

**Compile-time Polymorphism (Method Overloading)**:
- `Task.java`: Two constructors — `Task(int, String)` and `Task(int, String, String)`.
- `TaskManager.java`: Three `addTask` methods — `addTask(Task)`, `addTask(String)`, `addTask(String, String)`.

```java
// TaskManager.java - Method Overloading
public Task addTask(String title) {
    return addTask(title, "Medium"); // Calls the other overloaded method
}

public Task addTask(String title, String priority) {
    Task task = new Task(nextId++, title, priority);
    tasks.add(task);
    return task;
}
```

**Runtime Polymorphism (Method Overriding)**:
- `Task.java`: Overrides `toString()`, `equals()`, `hashCode()` from `Object`.
- All UI panels: Override `paintComponent()` from `JPanel` for custom rendering.

```java
// Task.java - Method Overriding
@Override
public String toString() {
    return "Task{id=" + id + ", title='" + title + "', ...}";
}
```

### 7.4 Abstraction

**Definition**: Hiding implementation details and showing only the essential features through abstract classes or interfaces.

**Implementation in this project**:
- `Displayable` interface — defines display contract without implementation.
- `TaskOperations` interface — defines CRUD operations without implementation.
- `TaskActionListener` interface — defines UI callback contract.
- `NavigationListener` interface — defines navigation callback contract.

```java
// TaskOperations.java - Abstraction
public interface TaskOperations {
    void addTask(Task task);
    boolean removeTask(int id);
    boolean editTask(int id, String newTitle, String newPriority);
    // ... concrete implementation is in TaskManager
}
```

---

## 8. Source Code

The complete source code is organized in the following files:

| # | File | Lines | Purpose |
|---|------|-------|---------|
| 1 | `src/todoapp/Main.java` | ~40 | Entry point |
| 2 | `src/todoapp/Displayable.java` | ~25 | Interface |
| 3 | `src/todoapp/Task.java` | ~130 | Model class |
| 4 | `src/todoapp/TaskOperations.java` | ~45 | Interface |
| 5 | `src/todoapp/TaskActionListener.java` | ~20 | Interface |
| 6 | `src/todoapp/NavigationListener.java` | ~20 | Interface |
| 7 | `src/todoapp/TaskManager.java` | ~130 | Service class |
| 8 | `src/todoapp/TaskStorage.java` | ~75 | File I/O |
| 9 | `src/todoapp/UIConstants.java` | ~110 | Constants |
| 10 | `src/todoapp/MainFrame.java` | ~430 | Main window |
| 11 | `src/todoapp/SidebarPanel.java` | ~170 | Sidebar |
| 12 | `src/todoapp/DashboardPanel.java` | ~150 | Dashboard |
| 13 | `src/todoapp/TaskPanel.java` | ~220 | Task card |

**Total: 13 Java source files, ~1,565 lines of code**

Refer to the individual `.java` files in the `src/todoapp/` directory for the full source code with detailed comments.

---

## 9. Output Screenshots

### How to Capture Screenshots

1. Compile and run the application:
   ```
   compile_and_run.bat
   ```
2. Use **Windows Snipping Tool** (Win + Shift + S) to capture:
   - **Screenshot 1**: Main application window (empty state)
   - **Screenshot 2**: Adding a task
   - **Screenshot 3**: Multiple tasks with different priorities
   - **Screenshot 4**: Completed tasks (checked checkboxes)
   - **Screenshot 5**: Filtering — Pending tasks only
   - **Screenshot 6**: Filtering — Completed tasks only
   - **Screenshot 7**: Dashboard statistics updated
   - **Screenshot 8**: Edit task dialog (GridBagLayout)
   - **Screenshot 9**: Delete confirmation dialog
   - **Screenshot 10**: Clear All confirmation dialog

### Expected Output Descriptions

| Screenshot | Description |
|------------|-------------|
| Main Window | Dark navy theme with header ("My Tasks"), sidebar (categories + dashboard), main content area, and footer. |
| Add Task | Text field with "What needs to be done?" placeholder, priority dropdown, and purple "+ Add Task" button. |
| Task Cards | Rounded dark cards with custom checkbox, task title, creation date, colour-coded priority badge, Edit and Delete buttons. |
| Completed Task | Green-filled checkbox with white checkmark, strikethrough title text, muted colours. |
| Dashboard | Shows total/completed/pending counts with colour-coded values and a green progress bar. |
| Edit Dialog | GridBagLayout dialog with Title text field and Priority dropdown. |

---

## 10. Testing

| # | Test Case | Expected Result | Status |
|---|-----------|-----------------|--------|
| 1 | Add a task with title "Buy groceries" | Task appears in the list with the selected priority | ✅ Pass |
| 2 | Add a task with empty input | Warning dialog "Please enter a task title!" appears | ✅ Pass |
| 3 | Press Enter to add a task | Task is added without clicking the button | ✅ Pass |
| 4 | Click the checkbox to complete a task | Checkbox fills green, title gets strikethrough | ✅ Pass |
| 5 | Click Edit and change the title | Edit dialog appears; task updates on OK | ✅ Pass |
| 6 | Click Delete on a task | Confirmation dialog appears; task removed on Yes | ✅ Pass |
| 7 | Click "Pending" in sidebar | Only pending (incomplete) tasks are shown | ✅ Pass |
| 8 | Click "Completed" in sidebar | Only completed tasks are shown | ✅ Pass |
| 9 | Click "All Tasks" in sidebar | All tasks are shown | ✅ Pass |
| 10 | Check dashboard statistics | Total, completed, pending counts update correctly; progress bar reflects percentage | ✅ Pass |
| 11 | Click "Clear All" | Confirmation dialog appears; all tasks removed on Yes | ✅ Pass |
| 12 | Close and reopen application | Previously saved tasks are loaded automatically from `data/tasks.dat` | ✅ Pass |
| 13 | Add tasks with different priorities | Priority badges show correct colours: High (red), Medium (amber), Low (green) | ✅ Pass |

---

## 11. Conclusion

This project successfully demonstrates the design and development of a **To-Do List Desktop Application** using Java Swing and AWT. The application provides a complete, functional task management system with a modern dark-themed user interface.

### Key Achievements:

1. **All four OOP pillars** (Encapsulation, Inheritance, Polymorphism, Abstraction) are clearly demonstrated with detailed comments in the source code.

2. **Multiple layout managers** (BorderLayout, FlowLayout, BoxLayout, GridBagLayout) are used throughout the application for responsive and professional UI arrangement.

3. **Event handling** using ActionListener, MouseListener, FocusListener, and WindowListener provides full interactivity.

4. **Data persistence** through Java Serialization ensures tasks survive application restarts.

5. **Clean, modular architecture** with 13 separate classes following the Single Responsibility Principle and MVC pattern.

6. The application compiles and runs without errors on JDK 17 and above.

---

**Developed by**: Dhananjay Subhash Palekar  
**Roll No**: IT2265 | **Division**: B  
**College**: Zeal College of Engineering and Research, Narhe, Pune  
**Academic Year**: 2026–27

