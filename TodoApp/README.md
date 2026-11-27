# My Tasks - To-Do List Application

A modern, professional desktop To-Do List application built with **Java Swing and AWT** for the Object-Oriented Programming CIE-2 Activity-6 practical assessment.

---

## Student Details

| Field           | Details                                            |
|-----------------|--------------------------------------------------|
| **Student Name**|Aditi Sutar                         |
| **Roll Number** | IT2266                                             |
| **Division**    | B                                                  |
| **College**     | Zeal College of Engineering and Research, Narhe, Pune |
| **Academic Year**| 2026–27                                           |
| **Subject**     | Object-Oriented Programming                       |
| **Activity**    | CIE-2 Activity-6                                   |

---

## Features

- **Add Task** – Enter a task title, select priority, and click Add (or press Enter).
- **Edit Task** – Click Edit on any task to change its title and priority.
- **Delete Task** – Click Delete with confirmation to remove a task.
- **Complete Task** – Click the custom checkbox to toggle completion status.
- **Filter Tasks** – View All, Pending, or Completed tasks from the sidebar.
- **Dashboard** – Live statistics: total, completed, pending counts, and progress bar.
- **Data Persistence** – Tasks are automatically saved to `data/tasks.dat` and restored on restart.
- **Clear All** – Remove all tasks at once with confirmation dialog.
- **Modern Dark Theme** – Professional navy/purple dark UI.

---

## Project Structure

```
TodoApp/
├── src/
│   └── todoapp/
│       ├── Main.java                  # Application entry point
│       ├── Displayable.java           # Interface (Abstraction)
│       ├── Task.java                  # Task model (Encapsulation, Polymorphism)
│       ├── TaskOperations.java        # Interface (Abstraction)
│       ├── TaskActionListener.java    # Callback interface (Abstraction)
│       ├── NavigationListener.java    # Callback interface (Abstraction)
│       ├── TaskManager.java           # Task CRUD operations (Abstraction, Polymorphism)
│       ├── TaskStorage.java           # File I/O persistence
│       ├── UIConstants.java           # Centralized UI colours, fonts, dimensions
│       ├── MainFrame.java             # Main window / controller
│       ├── SidebarPanel.java          # Sidebar navigation + dashboard
│       ├── DashboardPanel.java        # Task statistics panel
│       └── TaskPanel.java             # Individual task card UI
├── data/                              # Auto-created: saved task data
├── out/                               # Auto-created: compiled class files
├── compile_and_run.bat                # Windows build & run script
├── README.md                          # This file
└── REPORT.md                          # Detailed project report
```

---

## Prerequisites

- **Java Development Kit (JDK) 17** or above
- `java` and `javac` available on your system PATH

Verify your installation:
```bash
java -version
javac -version
```

---

## How to Compile and Run

### Option 1: Using the batch script (Windows)

```
cd TodoApp
compile_and_run.bat
```

### Option 2: Manual commands

```bash
cd TodoApp

# Compile
mkdir out
javac -d out src/todoapp/*.java

# Run
java -cp out todoapp.Main
```

### Option 3: Using an IDE

1. Open the `TodoApp` folder in **VS Code**, **IntelliJ IDEA**, **Eclipse**, or **NetBeans**.
2. Mark `src` as the source root.
3. Run `todoapp.Main` as the main class.

---

## Class Descriptions

| Class                | Role                                                             |
|----------------------|------------------------------------------------------------------|
| `Main`               | Entry point; launches the GUI on the Event Dispatch Thread.      |
| `Displayable`        | Interface defining display text and status methods (Abstraction).|
| `Task`               | Model class with private fields and getters/setters (Encapsulation). Implements Serializable and Displayable. |
| `TaskOperations`     | Interface defining all CRUD operations (Abstraction).            |
| `TaskActionListener` | Callback interface for task toggle/edit/delete events.           |
| `NavigationListener` | Callback interface for sidebar category selection.               |
| `TaskManager`        | Implements `TaskOperations`; manages the task list. Has overloaded `addTask` methods (Polymorphism). |
| `TaskStorage`        | Static utility for saving/loading tasks via Java serialization.  |
| `UIConstants`        | Centralizes all colours, fonts, and dimension constants.         |
| `MainFrame`          | Main JFrame; assembles all panels; handles events (Controller).  |
| `SidebarPanel`       | Sidebar with navigation buttons and embedded dashboard.          |
| `DashboardPanel`     | Displays total/completed/pending counts and a progress bar.      |
| `TaskPanel`          | Renders a single task as a styled card with actions.             |

---

## OOP Concepts Demonstrated

| Concept         | Where Used                                                        |
|-----------------|-------------------------------------------------------------------|
| **Encapsulation**   | `Task.java` – private fields with getters/setters; `TaskManager.java` – private list. |
| **Inheritance**     | All UI classes extend `JPanel` / `JFrame` (Swing class hierarchy). |
| **Polymorphism**    | Constructor overloading in `Task`; method overloading (`addTask`) in `TaskManager`; `toString()`, `equals()`, `hashCode()` overrides in `Task`; `paintComponent()` overrides in all UI panels. |
| **Abstraction**     | `Displayable`, `TaskOperations`, `TaskActionListener`, `NavigationListener` interfaces. |
| **Classes & Objects** | 13 separate classes with clear single-responsibility roles.     |

---

## Technologies Used

- Java SE (JDK 17+)
- Java Swing (JFrame, JPanel, JButton, JTextField, JComboBox, JScrollPane, JOptionPane, JLabel)
- Java AWT (Graphics2D, Color, Font, Cursor, Dimension, event listeners)
- Layout Managers: BorderLayout, FlowLayout, BoxLayout, GridBagLayout
- Event Handling: ActionListener, MouseListener, FocusListener, WindowListener
- File I/O: ObjectOutputStream, ObjectInputStream (Java Serialization)

---

## Screenshots

To capture screenshots of the running application:
1. Run the application.
2. Press **Win + Shift + S** (Windows Snipping Tool) to capture.
3. Save the screenshots and include them in your project report.

---

## License

This project was created for academic purposes as part of the OOP CIE-2 Activity-6 at Zeal College of Engineering and Research, Pune.

