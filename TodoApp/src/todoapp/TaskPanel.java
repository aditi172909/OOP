package todoapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * TaskPanel Class - Visual representation of a single Task
 * 
 * Each TaskPanel is a rounded card displaying:
 * - Custom checkbox (completed / pending)
 * - Task title (with strikethrough when completed)
 * - Creation date
 * - Priority badge (colour-coded)
 * - Edit and Delete action buttons
 * 
 * Demonstrates:
 * - Custom painting with Graphics2D (rounded cards, custom checkbox)
 * - BorderLayout and FlowLayout for component arrangement
 * - MouseListener for checkbox toggle and hover effects (AWT)
 * - ActionListener for edit / delete buttons
 * - Abstraction via TaskActionListener callback interface
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class TaskPanel extends JPanel {

    // Private fields - ENCAPSULATION
    private Task task;
    private TaskActionListener listener;

    /**
     * Constructs a TaskPanel for the given task.
     * 
     * @param task     the Task object to display
     * @param listener callback for toggle/edit/delete actions
     */
    public TaskPanel(Task task, TaskActionListener listener) {
        this.task = task;
        this.listener = listener;
        initUI();
    }

    /** Builds the task card UI */
    private void initUI() {
        setLayout(new BorderLayout(12, 0));
        setOpaque(false); // Let paintComponent draw the rounded background
        setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        // ===== LEFT: Custom Checkbox =====
        JPanel checkBox = createCheckBox();
        add(checkBox, BorderLayout.WEST);

        // ===== CENTER: Task info (title + date) =====
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        // Title label (with strikethrough for completed tasks)
        String titleHtml = task.isCompleted()
                ? "<html><s>" + escapeHtml(task.getTitle()) + "</s></html>"
                : escapeHtml(task.getTitle());
        JLabel titleLabel = new JLabel(titleHtml);
        titleLabel.setFont(task.isCompleted()
                ? UIConstants.TASK_COMPLETED_FONT : UIConstants.TASK_TITLE_FONT);
        titleLabel.setForeground(task.isCompleted()
                ? UIConstants.TEXT_MUTED : UIConstants.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(titleLabel);

        infoPanel.add(Box.createVerticalStrut(3));

        // Date label
        JLabel dateLabel = new JLabel("Created: " + task.getFormattedDate());
        dateLabel.setFont(UIConstants.SMALL_FONT);
        dateLabel.setForeground(UIConstants.TEXT_MUTED);
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(dateLabel);

        add(infoPanel, BorderLayout.CENTER);

        // ===== RIGHT: Priority badge + action buttons =====
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        rightPanel.setOpaque(false);

        // Priority badge
        rightPanel.add(createPriorityBadge());

        // Edit button
        JButton editBtn = createActionButton("Edit", UIConstants.BLUE);
        editBtn.addActionListener(e -> listener.onTaskEdit(task.getId()));
        rightPanel.add(editBtn);

        // Delete button
        JButton deleteBtn = createActionButton("Delete", UIConstants.RED);
        deleteBtn.addActionListener(e -> listener.onTaskDelete(task.getId()));
        rightPanel.add(deleteBtn);

        add(rightPanel, BorderLayout.EAST);
    }

    /**
     * Paints a rounded-rectangle card background.
     * Overrides paintComponent for custom rendering.
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(UIConstants.BG_CARD);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                UIConstants.CORNER_RADIUS, UIConstants.CORNER_RADIUS);
        g2.dispose();
    }

    /**
     * Creates a custom-painted checkbox panel.
     * Uses MouseListener (AWT) for toggling the task on click.
     */
    private JPanel createCheckBox() {
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int size = 22;
                int x = (getWidth() - size) / 2;
                int y = (getHeight() - size) / 2;

                if (task.isCompleted()) {
                    // Filled green square with checkmark
                    g2.setColor(UIConstants.GREEN);
                    g2.fillRoundRect(x, y, size, size, 6, 6);
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(2.5f,
                            BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine(x + 5, y + 11, x + 9, y + 16);
                    g2.drawLine(x + 9, y + 16, x + 17, y + 6);
                } else {
                    // Empty rounded border
                    g2.setColor(UIConstants.BORDER);
                    g2.setStroke(new BasicStroke(2f));
                    g2.drawRoundRect(x + 1, y + 1, size - 2, size - 2, 6, 6);
                }
                g2.dispose();
            }
        };
        box.setOpaque(false);
        box.setPreferredSize(new Dimension(34, 34));
        box.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // MouseListener (AWT) for toggling completion
        box.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                listener.onTaskToggle(task.getId());
            }
        });
        return box;
    }

    /**
     * Creates a colour-coded priority badge label.
     */
    private JLabel createPriorityBadge() {
        Color priorityColor = UIConstants.getPriorityColor(task.getPriority());

        JLabel badge = new JLabel(task.getPriority()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                // Semi-transparent coloured background
                g2.setColor(new Color(priorityColor.getRed(),
                        priorityColor.getGreen(), priorityColor.getBlue(), 40));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        badge.setForeground(priorityColor);
        badge.setFont(UIConstants.SMALL_FONT);
        badge.setOpaque(false);
        badge.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        return badge;
    }

    /**
     * Creates a small styled action button (Edit / Delete).
     * Uses custom paintComponent for rounded background.
     */
    private JButton createActionButton(String text, Color bgColor) {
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
                    // Semi-transparent normal state
                    paintColor = new Color(bgColor.getRed(), bgColor.getGreen(),
                            bgColor.getBlue(), 60);
                }
                g2.setColor(paintColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setForeground(bgColor);
        button.setFont(UIConstants.SMALL_FONT);
        button.setPreferredSize(new Dimension(60, 28));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    /**
     * Escapes HTML special characters in a string to prevent
     * rendering issues in JLabel HTML mode.
     */
    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
}

