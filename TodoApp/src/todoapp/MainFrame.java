package todoapp;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * MainFrame Class - Main application window (Controller)
 * 
 * This is the central JFrame that assembles the entire application UI
 * and coordinates interactions between all panels and the TaskManager.
 * 
 * Layout Structure (BorderLayout):
 * ┌─────────────── NORTH (Header) ──────────────────┐
 * │  WEST (Sidebar) │     CENTER (Main Content)      │
 * │                  │  Input area + scrollable list  │
 * └─────────────── SOUTH (Footer) ──────────────────┘
 * 
 * Demonstrates:
 * - BorderLayout, FlowLayout, BoxLayout, GridBagLayout
 * - ActionListener, MouseListener, WindowListener (AWT event handling)
 * - Implements TaskActionListener and NavigationListener interfaces
 *   (Abstraction + Polymorphism)
 * - Custom scroll bar painting (Graphics2D)
 * - Encapsulation of application state
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class MainFrame extends JFrame
        implements TaskActionListener, NavigationListener {

    // ===== Private Fields - ENCAPSULATION =====
    private TaskManager taskManager;
    private JPanel taskListPanel;
    private JTextField inputField;
    private JComboBox<String> priorityCombo;
    private SidebarPanel sidebarPanel;
    private String currentFilter = "All";
    private JLabel taskCountLabel;

    // Placeholder text constant
    private static final String PLACEHOLDER = "What needs to be done?";

    /**
     * Constructs the main application window.
     * Loads any previously saved tasks and sets up the UI.
     */
    public MainFrame() {
        // Initialize the task manager (business logic)
        taskManager = new TaskManager();

        // Load saved tasks from file (data persistence)
        List<Task> savedTasks = TaskStorage.loadTasks();
        if (savedTasks != null && !savedTasks.isEmpty()) {
            taskManager.setTasks(savedTasks);
        }

        // Build the UI
        initUI();

        // Initial refresh to populate the task list and dashboard
        refreshUI();

        // WindowListener (AWT) - auto-save on application close
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                TaskStorage.saveTasks(taskManager.getAllTasks());
                dispose();
                System.exit(0);
            }
        });
    }

    // ================================================================
    //  UI INITIALIZATION
    // ================================================================

    /** Sets up the main frame properties and assembles all panels */
    private void initUI() {
        setTitle("My Tasks - To-Do List Application");
        setSize(1100, 750);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        getContentPane().setBackground(UIConstants.BG_PRIMARY);
        setLayout(new BorderLayout(0, 0)); // Main layout manager
        setIconImage(createAppIcon());

        // Assemble layout regions
        add(createHeaderPanel(), BorderLayout.NORTH);

        sidebarPanel = new SidebarPanel(this); // 'this' implements NavigationListener
        add(sidebarPanel, BorderLayout.WEST);

        add(createMainContent(), BorderLayout.CENTER);
        add(createFooterPanel(), BorderLayout.SOUTH);
    }

    /**
     * Creates a simple 32x32 application icon (purple circle + checkmark).
     */
    private Image createAppIcon() {
        BufferedImage img = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(UIConstants.ACCENT);
        g2.fillOval(2, 2, 28, 28);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(8, 16, 13, 22);
        g2.drawLine(13, 22, 24, 10);
        g2.dispose();
        return img;
    }

    // ================================================================
    //  HEADER PANEL (BorderLayout: NORTH)
    // ================================================================

    /** Creates the top header with title, subtitle, and current date */
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIConstants.BG_HEADER);
        header.setPreferredSize(new Dimension(0, UIConstants.HEADER_HEIGHT));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UIConstants.BORDER),
                BorderFactory.createEmptyBorder(12, 25, 12, 25)));

        // Left side: title + subtitle
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel("My Tasks");
        titleLabel.setFont(UIConstants.TITLE_FONT);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Stay organized, stay productive");
        subtitleLabel.setFont(UIConstants.SUBTITLE_FONT);
        subtitleLabel.setForeground(UIConstants.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(2));
        titlePanel.add(subtitleLabel);

        // Right side: current date
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMMM dd, yyyy");
        JLabel dateLabel = new JLabel(sdf.format(new Date()));
        dateLabel.setFont(UIConstants.SUBTITLE_FONT);
        dateLabel.setForeground(UIConstants.TEXT_SECONDARY);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(dateLabel, BorderLayout.EAST);

        return header;
    }

    // ================================================================
    //  FOOTER PANEL (BorderLayout: SOUTH)
    // ================================================================

    /** Creates the bottom footer with developer information */
    private JPanel createFooterPanel() {
        // FlowLayout for centering the footer text
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        footer.setBackground(UIConstants.BG_HEADER);
        footer.setPreferredSize(new Dimension(0, UIConstants.FOOTER_HEIGHT));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIConstants.BORDER));

        JLabel footerLabel = new JLabel(
                "Developed by Dhananjay Subhash Palekar  |  "
                        + "Roll No: IT2265  |  Division B");
        footerLabel.setFont(UIConstants.SMALL_FONT);
        footerLabel.setForeground(UIConstants.TEXT_MUTED);

        footer.add(footerLabel);
        return footer;
    }

    // ================================================================
    //  MAIN CONTENT PANEL (BorderLayout: CENTER)
    // ================================================================

    /** Creates the central content area: welcome, input, task list, bottom bar */
    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIConstants.BG_PRIMARY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));

        // ----- Top: Welcome message + input area -----
        JPanel topSection = new JPanel();
        topSection.setLayout(new BoxLayout(topSection, BoxLayout.Y_AXIS));
        topSection.setOpaque(false);

        JLabel welcomeLabel = new JLabel("Welcome! Manage your tasks below.");
        welcomeLabel.setFont(UIConstants.HEADING_FONT);
        welcomeLabel.setForeground(UIConstants.TEXT_PRIMARY);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topSection.add(welcomeLabel);
        topSection.add(Box.createVerticalStrut(15));

        JPanel inputPanel = createInputPanel();
        inputPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topSection.add(inputPanel);
        topSection.add(Box.createVerticalStrut(5));

        mainPanel.add(topSection, BorderLayout.NORTH);

        // ----- Center: Scrollable task list -----
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));
        taskListPanel.setBackground(UIConstants.BG_PRIMARY);
        taskListPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 5));

        JScrollPane scrollPane = createStyledScrollPane(taskListPanel);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ----- Bottom: Task count + Clear All button -----
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(UIConstants.BG_PRIMARY);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        taskCountLabel = new JLabel("0 task(s)");
        taskCountLabel.setFont(UIConstants.SMALL_FONT);
        taskCountLabel.setForeground(UIConstants.TEXT_MUTED);

        JButton clearAllBtn = createStyledButton("Clear All", UIConstants.RED);
        clearAllBtn.setPreferredSize(new Dimension(120, 32));
        clearAllBtn.addActionListener(e -> clearAllTasks());

        bottomPanel.add(taskCountLabel, BorderLayout.WEST);
        bottomPanel.add(clearAllBtn, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    // ================================================================
    //  INPUT PANEL (task entry area)
    // ================================================================

    /**
     * Creates the task input area with text field, priority selector, and
     * Add button. Uses BorderLayout for responsive resizing.
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(UIConstants.BG_PRIMARY);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        // --- Text input field ---
        inputField = new JTextField(PLACEHOLDER);
        inputField.setFont(UIConstants.BODY_FONT);
        inputField.setBackground(UIConstants.BG_INPUT);
        inputField.setForeground(UIConstants.TEXT_MUTED);
        inputField.setCaretColor(UIConstants.TEXT_PRIMARY);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER, 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));

        // Placeholder focus behaviour
        inputField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (inputField.getText().equals(PLACEHOLDER)) {
                    inputField.setText("");
                    inputField.setForeground(UIConstants.TEXT_PRIMARY);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (inputField.getText().trim().isEmpty()) {
                    inputField.setText(PLACEHOLDER);
                    inputField.setForeground(UIConstants.TEXT_MUTED);
                }
            }
        });

        // ActionListener: press Enter to add task
        inputField.addActionListener(e -> addTask());

        // --- Priority dropdown ---
        priorityCombo = new JComboBox<>(new String[]{"Medium", "High", "Low"});
        priorityCombo.setFont(UIConstants.BODY_FONT);
        priorityCombo.setBackground(UIConstants.BG_INPUT);
        priorityCombo.setForeground(UIConstants.TEXT_PRIMARY);
        priorityCombo.setPreferredSize(new Dimension(110, 42));
        priorityCombo.setBorder(BorderFactory.createLineBorder(UIConstants.BORDER, 1));

        // Custom renderer for dark-theme dropdown
        priorityCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list,
                    Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index,
                        isSelected, cellHasFocus);
                setBackground(isSelected ? UIConstants.ACCENT : UIConstants.BG_INPUT);
                setForeground(UIConstants.TEXT_PRIMARY);
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                return this;
            }
        });

        // --- Add button ---
        JButton addButton = createStyledButton("+ Add Task", UIConstants.ACCENT);
        addButton.setPreferredSize(new Dimension(130, 42));
        addButton.addActionListener(e -> addTask());

        // --- Right side: priority + add ---
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightPanel.setOpaque(false);
        rightPanel.add(priorityCombo);
        rightPanel.add(addButton);

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);

        return panel;
    }

    // ================================================================
    //  STYLED COMPONENTS
    // ================================================================

    /**
     * Creates a rounded styled button with custom paint.
     * Hover and press states change the background colour.
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                Color paintColor;
                if (getModel().isPressed()) {
                    paintColor = bgColor.darker();
                } else if (getModel().isRollover()) {
                    paintColor = bgColor.brighter();
                } else {
                    paintColor = bgColor;
                }

                g2.setColor(paintColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setForeground(Color.WHITE);
        button.setFont(UIConstants.BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    /**
     * Creates a scroll pane with a minimal custom scrollbar that matches
     * the dark theme. Arrow buttons are hidden.
     */
    private JScrollPane createStyledScrollPane(JPanel content) {
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(UIConstants.BG_PRIMARY);
        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));

        // Custom scrollbar UI for the dark theme
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = UIConstants.ACCENT;
                this.trackColor = UIConstants.BG_PRIMARY;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton btn = new JButton();
                Dimension zero = new Dimension(0, 0);
                btn.setPreferredSize(zero);
                btn.setMinimumSize(zero);
                btn.setMaximumSize(zero);
                return btn;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c,
                    Rectangle thumbBounds) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(UIConstants.ACCENT.getRed(),
                        UIConstants.ACCENT.getGreen(),
                        UIConstants.ACCENT.getBlue(), 150));
                g2.fillRoundRect(thumbBounds.x + 1, thumbBounds.y,
                        thumbBounds.width - 2, thumbBounds.height, 8, 8);
                g2.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c,
                    Rectangle trackBounds) {
                // Intentionally empty for a clean minimal look
            }
        });

        return scrollPane;
    }

    // ================================================================
    //  TASK OPERATIONS
    // ================================================================

    /** Adds a new task from the input field, then refreshes the UI */
    private void addTask() {
        String title = inputField.getText().trim();

        // Prevent empty or placeholder submissions
        if (title.isEmpty() || title.equals(PLACEHOLDER)) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a task title!",
                    "Empty Task",
                    JOptionPane.WARNING_MESSAGE);
            inputField.requestFocus();
            return;
        }

        String priority = (String) priorityCombo.getSelectedItem();
        taskManager.addTask(title, priority); // Method overloading (Polymorphism)

        // Reset input field
        inputField.setText("");
        inputField.requestFocus();

        refreshUI();
    }

    /** Shows a confirmation dialog before deleting all tasks */
    private void clearAllTasks() {
        if (taskManager.getTotalCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No tasks to clear!",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete all tasks?\n"
                        + "This action cannot be undone.",
                "Clear All Tasks",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            taskManager.clearAllTasks();
            refreshUI();
        }
    }

    // ================================================================
    //  TaskActionListener IMPLEMENTATION (Interface / Abstraction)
    // ================================================================

    /** Toggle a task's completion status */
    @Override
    public void onTaskToggle(int taskId) {
        taskManager.toggleTask(taskId);
        refreshUI();
    }

    /**
     * Edit a task: shows a dialog with title and priority fields.
     * Uses GridBagLayout for the dialog panel layout.
     */
    @Override
    public void onTaskEdit(int taskId) {
        Task task = taskManager.getTaskById(taskId);
        if (task == null) return;

        // Build edit dialog panel using GridBagLayout
        JPanel editPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField titleField = new JTextField(task.getTitle(), 25);
        titleField.setFont(UIConstants.BODY_FONT);

        JComboBox<String> priorityEdit =
                new JComboBox<>(new String[]{"High", "Medium", "Low"});
        priorityEdit.setSelectedItem(task.getPriority());
        priorityEdit.setFont(UIConstants.BODY_FONT);

        gbc.gridx = 0; gbc.gridy = 0;
        editPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        editPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        editPanel.add(new JLabel("Priority:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        editPanel.add(priorityEdit, gbc);

        int result = JOptionPane.showConfirmDialog(this, editPanel,
                "Edit Task", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String newTitle = titleField.getText().trim();
            if (!newTitle.isEmpty()) {
                taskManager.editTask(taskId, newTitle,
                        (String) priorityEdit.getSelectedItem());
                refreshUI();
            }
        }
    }

    /** Delete a task with confirmation */
    @Override
    public void onTaskDelete(int taskId) {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this task?",
                "Delete Task",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            taskManager.removeTask(taskId);
            refreshUI();
        }
    }

    // ================================================================
    //  NavigationListener IMPLEMENTATION (Interface / Abstraction)
    // ================================================================

    /** Updates the filter and refreshes the task list */
    @Override
    public void onCategorySelected(String category) {
        currentFilter = category;
        refreshUI();
    }

    // ================================================================
    //  UI REFRESH
    // ================================================================

    /**
     * Central method that rebuilds the visible task list, updates the
     * dashboard statistics, and auto-saves to disk.
     * Called whenever a task is added, edited, deleted, toggled, or
     * the filter category changes.
     */
    public void refreshUI() {
        taskListPanel.removeAll();

        List<Task> filteredTasks = getFilteredTasks();

        if (filteredTasks.isEmpty()) {
            // --- Empty state ---
            JPanel emptyPanel = new JPanel();
            emptyPanel.setLayout(new BoxLayout(emptyPanel, BoxLayout.Y_AXIS));
            emptyPanel.setOpaque(false);
            emptyPanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 0, 0));

            JLabel emptyText = new JLabel("No tasks found");
            emptyText.setFont(UIConstants.HEADING_FONT);
            emptyText.setForeground(UIConstants.TEXT_SECONDARY);
            emptyText.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel emptySubtext = new JLabel("Add a new task to get started!");
            emptySubtext.setFont(UIConstants.SUBTITLE_FONT);
            emptySubtext.setForeground(UIConstants.TEXT_MUTED);
            emptySubtext.setAlignmentX(Component.CENTER_ALIGNMENT);

            emptyPanel.add(emptyText);
            emptyPanel.add(Box.createVerticalStrut(8));
            emptyPanel.add(emptySubtext);
            taskListPanel.add(emptyPanel);
        } else {
            // --- Render each task as a TaskPanel card ---
            for (Task task : filteredTasks) {
                TaskPanel tp = new TaskPanel(task, this); // 'this' = TaskActionListener
                tp.setAlignmentX(Component.LEFT_ALIGNMENT);
                tp.setMaximumSize(new Dimension(Integer.MAX_VALUE,
                        tp.getPreferredSize().height));
                taskListPanel.add(tp);
                taskListPanel.add(Box.createVerticalStrut(8));
            }
            // Absorb remaining vertical space
            taskListPanel.add(Box.createVerticalGlue());
        }

        taskListPanel.revalidate();
        taskListPanel.repaint();

        // Update dashboard stats
        sidebarPanel.getDashboardPanel().updateStats(
                taskManager.getTotalCount(),
                taskManager.getCompletedCount(),
                taskManager.getPendingCount(),
                taskManager.getCompletionPercentage());

        // Update bottom task count
        taskCountLabel.setText(filteredTasks.size() + " task(s) shown");

        // Auto-save to disk
        TaskStorage.saveTasks(taskManager.getAllTasks());
    }

    /**
     * Returns the task list filtered by the currently selected category.
     */
    private List<Task> getFilteredTasks() {
        switch (currentFilter) {
            case "Pending":   return taskManager.getPendingTasks();
            case "Completed": return taskManager.getCompletedTasks();
            default:          return taskManager.getAllTasks();
        }
    }
}

