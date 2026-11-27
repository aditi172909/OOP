package todoapp;

import java.awt.Color;
import java.awt.Font;

/**
 * UIConstants Class - Centralized UI styling constants
 * 
 * Stores all color, font, and dimension constants used across the
 * application UI. Centralizing these values promotes consistency
 * and makes it easy to modify the application's visual theme
 * from a single location.
 * 
 * @author Dhananjay Subhash Palekar
 * @version 1.0
 */
public final class UIConstants {

    // ===== COLOR PALETTE - Modern Dark Theme =====

    /** Main background - Deep navy */
    public static final Color BG_PRIMARY = new Color(15, 15, 35);

    /** Sidebar background - Slightly lighter navy */
    public static final Color BG_SIDEBAR = new Color(20, 25, 55);

    /** Card/panel background - For task cards */
    public static final Color BG_CARD = new Color(28, 32, 68);

    /** Input field background */
    public static final Color BG_INPUT = new Color(22, 27, 58);

    /** Header and footer background */
    public static final Color BG_HEADER = new Color(18, 20, 48);

    /** Hover state background */
    public static final Color BG_HOVER = new Color(35, 40, 80);

    /** Active/Selected state background */
    public static final Color BG_ACTIVE = new Color(50, 35, 100);

    // ===== TEXT COLORS =====

    /** Primary text - Bright white/lavender */
    public static final Color TEXT_PRIMARY = new Color(230, 230, 250);

    /** Secondary text - Muted gray-blue */
    public static final Color TEXT_SECONDARY = new Color(140, 150, 180);

    /** Disabled / very muted text */
    public static final Color TEXT_MUTED = new Color(100, 110, 140);

    // ===== ACCENT COLORS =====

    /** Primary accent - Purple */
    public static final Color ACCENT = new Color(124, 58, 237);

    /** Light accent - Lighter purple for active items */
    public static final Color ACCENT_LIGHT = new Color(149, 92, 246);

    /** Success - Green (completed tasks, low priority) */
    public static final Color GREEN = new Color(16, 185, 129);

    /** Danger - Red (delete actions, high priority) */
    public static final Color RED = new Color(239, 68, 68);

    /** Warning - Amber (medium priority) */
    public static final Color YELLOW = new Color(245, 158, 11);

    /** Info - Blue (edit actions) */
    public static final Color BLUE = new Color(59, 130, 246);

    /** Border / separator color */
    public static final Color BORDER = new Color(50, 55, 90);

    // ===== FONTS =====

    /** Large title font (header) */
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 26);

    /** Subtitle font */
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 13);

    /** Section heading font */
    public static final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 15);

    /** Body text font */
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    /** Small text font (dates, labels) */
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 11);

    /** Button text font */
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    /** Task title font */
    public static final Font TASK_TITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    /** Task title font when completed (italic) */
    public static final Font TASK_COMPLETED_FONT = new Font("Segoe UI", Font.ITALIC, 14);

    // ===== DIMENSIONS =====

    /** Sidebar width in pixels */
    public static final int SIDEBAR_WIDTH = 240;

    /** Header height in pixels */
    public static final int HEADER_HEIGHT = 80;

    /** Footer height in pixels */
    public static final int FOOTER_HEIGHT = 40;

    /** Standard padding in pixels */
    public static final int PADDING = 15;

    /** Corner radius for rounded cards/buttons */
    public static final int CORNER_RADIUS = 12;

    // Private constructor prevents instantiation (utility class)
    private UIConstants() {
        throw new UnsupportedOperationException("UIConstants is a utility class.");
    }

    /**
     * Returns the colour associated with a priority level.
     * 
     * @param priority "High", "Medium", or "Low"
     * @return the matching colour
     */
    public static Color getPriorityColor(String priority) {
        switch (priority) {
            case "High":   return RED;
            case "Medium": return YELLOW;
            case "Low":    return GREEN;
            default:       return TEXT_SECONDARY;
        }
    }
}

