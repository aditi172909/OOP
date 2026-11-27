package todoapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * SidebarPanel Class - Navigation sidebar with category filters and dashboard
 * 
 * Provides navigation buttons for filtering tasks by category
 * (All, Pending, Completed) and embeds a DashboardPanel for statistics.
 * 
 * Demonstrates:
 * - BoxLayout for vertical component arrangement
 * - Custom button painting with Graphics2D
 * - Abstraction via NavigationListener callback interface
 * - MouseListener for hover effects (AWT event handling)
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class SidebarPanel extends JPanel {

    // Private fields - ENCAPSULATION
    private NavigationListener listener;
    private DashboardPanel dashboardPanel;
    private String activeCategory = "All";
    private Map<String, JButton> navButtons = new LinkedHashMap<>();

    /**
     * Constructs the sidebar with the given navigation listener.
     * 
     * @param listener callback to notify when a category is selected
     */
    public SidebarPanel(NavigationListener listener) {
        this.listener = listener;
        this.dashboardPanel = new DashboardPanel();
        initUI();
    }

    /** Builds the sidebar UI layout */
    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.BG_SIDEBAR);
        setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 0));
        // Right border acts as a visual separator
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UIConstants.BORDER));

        // Content panel with vertical layout
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(UIConstants.BG_SIDEBAR);
        content.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        // --- Categories section ---
        JLabel navTitle = new JLabel("CATEGORIES");
        navTitle.setFont(UIConstants.SMALL_FONT);
        navTitle.setForeground(UIConstants.TEXT_MUTED);
        navTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(navTitle);
        content.add(Box.createVerticalStrut(12));

        // Navigation buttons
        addNavButton(content, "All", "All Tasks");
        addNavButton(content, "Pending", "Pending Tasks");
        addNavButton(content, "Completed", "Completed Tasks");

        content.add(Box.createVerticalStrut(30));

        // --- Dashboard section ---
        dashboardPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        dashboardPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
        content.add(dashboardPanel);

        // Push remaining space down
        content.add(Box.createVerticalGlue());

        add(content, BorderLayout.CENTER);
    }

    /**
     * Creates and adds a styled navigation button to the sidebar.
     * Uses custom paintComponent for active/hover backgrounds.
     */
    private void addNavButton(JPanel parent, String category, String label) {
        // Custom-painted button for modern look
        JButton button = new JButton("  " + label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                // Active state: accent background
                if (category.equals(activeCategory)) {
                    g2.setColor(UIConstants.BG_ACTIVE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }
                // Hover state
                else if (getModel().isRollover()) {
                    g2.setColor(UIConstants.BG_HOVER);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }

                g2.dispose();
                super.paintComponent(g); // Paint the label text
            }
        };

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(UIConstants.BODY_FONT);
        button.setForeground(category.equals(activeCategory)
                ? UIConstants.ACCENT_LIGHT : UIConstants.TEXT_SECONDARY);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setPreferredSize(new Dimension(200, 40));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Click handler - notify listener
        button.addActionListener(e -> {
            activeCategory = category;
            updateButtonStyles();
            listener.onCategorySelected(category);
        });

        navButtons.put(category, button);
        parent.add(button);
        parent.add(Box.createVerticalStrut(4));
    }

    /**
     * Updates the foreground colour of all navigation buttons
     * to reflect the currently active category.
     */
    private void updateButtonStyles() {
        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            boolean isActive = entry.getKey().equals(activeCategory);
            entry.getValue().setForeground(
                    isActive ? UIConstants.ACCENT_LIGHT : UIConstants.TEXT_SECONDARY);
            entry.getValue().repaint();
        }
    }

    /**
     * Returns the embedded DashboardPanel so the main frame can update it.
     */
    public DashboardPanel getDashboardPanel() {
        return dashboardPanel;
    }
}

