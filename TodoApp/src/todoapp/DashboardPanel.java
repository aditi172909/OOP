package todoapp;

import javax.swing.*;
import java.awt.*;

/**
 * DashboardPanel Class - Displays task statistics
 * 
 * Shows a summary dashboard with:
 * - Total task count
 * - Completed task count
 * - Pending task count
 * - Completion percentage with a custom progress bar
 * 
 * Demonstrates:
 * - Custom painting with Graphics2D (paintComponent override)
 * - BoxLayout for vertical arrangement of stats
 * - Encapsulation of dashboard state and update logic
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public class DashboardPanel extends JPanel {

    // Private fields - ENCAPSULATION
    private JLabel totalValueLabel;
    private JLabel completedValueLabel;
    private JLabel pendingValueLabel;
    private JLabel percentLabel;
    private int completionPercent = 0;
    private JPanel progressBarPanel;

    /**
     * Constructs the dashboard panel with default (zero) statistics.
     */
    public DashboardPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false); // Let paintComponent handle background
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        buildUI();
    }

    /** Assembles all child components */
    private void buildUI() {
        // Section title
        JLabel title = new JLabel("Dashboard");
        title.setFont(UIConstants.HEADING_FONT);
        title.setForeground(UIConstants.TEXT_PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(18));

        // Stat rows
        totalValueLabel = new JLabel("0");
        completedValueLabel = new JLabel("0");
        pendingValueLabel = new JLabel("0");

        add(createStatRow("Total Tasks", totalValueLabel, UIConstants.BLUE));
        add(Box.createVerticalStrut(10));
        add(createStatRow("Completed", completedValueLabel, UIConstants.GREEN));
        add(Box.createVerticalStrut(10));
        add(createStatRow("Pending", pendingValueLabel, UIConstants.YELLOW));
        add(Box.createVerticalStrut(18));

        // Percentage label
        percentLabel = new JLabel("0% Complete");
        percentLabel.setFont(UIConstants.SMALL_FONT);
        percentLabel.setForeground(UIConstants.TEXT_SECONDARY);
        percentLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(percentLabel);
        add(Box.createVerticalStrut(6));

        // Custom progress bar
        progressBarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                // Track background
                g2.setColor(UIConstants.BG_INPUT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                // Filled portion
                if (completionPercent > 0) {
                    int fillWidth = (int) (getWidth() * completionPercent / 100.0);
                    fillWidth = Math.max(fillWidth, 10); // minimum visible width
                    g2.setColor(UIConstants.GREEN);
                    g2.fillRoundRect(0, 0, fillWidth, getHeight(), 10, 10);
                }
                g2.dispose();
            }
        };
        progressBarPanel.setPreferredSize(new Dimension(200, 10));
        progressBarPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 10));
        progressBarPanel.setOpaque(false);
        progressBarPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(progressBarPanel);
    }

    /**
     * Creates a single stat row with a label and a coloured value.
     */
    private JPanel createStatRow(String label, JLabel valueLabel, Color valueColor) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(UIConstants.BODY_FONT);
        labelComp.setForeground(UIConstants.TEXT_SECONDARY);

        valueLabel.setFont(UIConstants.HEADING_FONT);
        valueLabel.setForeground(valueColor);

        row.add(labelComp, BorderLayout.WEST);
        row.add(valueLabel, BorderLayout.EAST);
        return row;
    }

    /**
     * Paints a rounded-rectangle card background.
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
     * Updates all dashboard statistics and repaints the progress bar.
     * 
     * @param total      total number of tasks
     * @param completed  number of completed tasks
     * @param pending    number of pending tasks
     * @param percentage completion percentage (0–100)
     */
    public void updateStats(int total, int completed, int pending, double percentage) {
        totalValueLabel.setText(String.valueOf(total));
        completedValueLabel.setText(String.valueOf(completed));
        pendingValueLabel.setText(String.valueOf(pending));
        completionPercent = (int) percentage;
        percentLabel.setText(completionPercent + "% Complete");
        progressBarPanel.repaint();
    }
}

