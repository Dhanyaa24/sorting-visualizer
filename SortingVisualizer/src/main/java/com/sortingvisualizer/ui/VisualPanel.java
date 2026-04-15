package com.sortingvisualizer.ui;
 
import javax.swing.*;
import java.awt.*;
import java.util.*;
 
/**
 * VisualPanel is responsible for rendering the array visualization.
 * It displays array elements as vertical bars with different colors based on their state.
 */
public class VisualPanel extends JPanel {
 
    private int[] array;
    private int arraySize;
    private int maxValue;
 
    // Indices for highlighting different states
    private Set<Integer> comparingIndices = new HashSet<>();
    private Set<Integer> sortedIndices = new HashSet<>();
    private int currentIndex = -1;
 
    // Color configuration
    private static final Color COLOR_DEFAULT = new Color(70, 130, 180);      // Steel blue
    private static final Color COLOR_COMPARING = new Color(220, 20, 60);      // Crimson
    private static final Color COLOR_SORTED = new Color(34, 139, 34);         // Forest green
    private static final Color COLOR_BACKGROUND = new Color(240, 240, 240);   // Light gray
    private static final Color COLOR_BORDER = new Color(100, 100, 100);       // Dark gray
 
    // Animation settings
    private int animationDelay = 50; // milliseconds
 
    /**
     * Constructor initializing the panel with default array size.
     * OPTIMIZED: Default delay is 5ms for fast visualization
     */
    public VisualPanel() {
        this.arraySize = 50; // Optimized for faster rendering
        this.maxValue = 300;
        setBackground(COLOR_BACKGROUND);
        setPreferredSize(new Dimension(1000, 600));
        this.animationDelay = 5; // OPTIMIZED: 5ms default (was 50ms)
    }
 
    /**
     * Sets the array to be visualized.
     * 
     * @param array The array to visualize
     */
    public synchronized void setArray(int[] array) {
        this.array = array;
        this.arraySize = array.length;
        // Find max value in array for proper scaling
        this.maxValue = 0;
        for (int val : array) {
            if (val > maxValue) {
                maxValue = val;
            }
        }
        clearHighlights();
        repaint();
    }
 
    /**
     * Gets the current array being visualized.
     * 
     * @return The array
     */
    public synchronized int[] getArray() {
        return array;
    }
 
    /**
     * Updates the array and repaints immediately.
     * This is called frequently during sorting.
     * 
     * @param array The updated array
     */
    public synchronized void updateArray(int[] array) {
        this.array = array;
        repaint();
    }
 
    /**
     * Sets indices that are currently being compared (highlighted in red).
     * 
     * @param indices The indices being compared
     */
    public synchronized void setComparingIndices(int... indices) {
        comparingIndices.clear();
        for (int idx : indices) {
            if (idx >= 0 && idx < arraySize) {
                comparingIndices.add(idx);
            }
        }
        repaint();
    }
 
    /**
     * Adds indices to the sorted set (highlighted in green).
     * 
     * @param indices The indices to mark as sorted
     */
    public synchronized void addSortedIndices(int... indices) {
        for (int idx : indices) {
            if (idx >= 0 && idx < arraySize) {
                sortedIndices.add(idx);
            }
        }
        repaint();
    }
 
    /**
     * Sets the current index being processed.
     * 
     * @param index The current index
     */
    public synchronized void setCurrentIndex(int index) {
        this.currentIndex = index;
        repaint();
    }
 
    /**
     * Clears all highlighting.
     */
    public synchronized void clearHighlights() {
        comparingIndices.clear();
        sortedIndices.clear();
        currentIndex = -1;
        repaint();
    }
 
    /**
     * Sets the animation delay (speed control).
     * 
     * @param delay The delay in milliseconds
     */
    public void setAnimationDelay(int delay) {
        this.animationDelay = delay;
    }
 
    /**
     * Gets the current animation delay.
     * 
     * @return The delay in milliseconds
     */
    public int getAnimationDelay() {
        return animationDelay;
    }
 
    /**
     * Pauses the sorting visualization for a specified time.
     * This allows the user to see the comparison step-by-step.
     * OPTIMIZED: Skips sleep if delay is very small for maximum speed
     */
    public void sleep() {
        try {
            if (animationDelay > 0) {
                Thread.sleep(animationDelay);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
 
    /**
     * Paints the visualization.
     * Renders each array element as a vertical bar with appropriate coloring.
     * 
     * @param g The graphics object
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
 
        if (array == null || array.length == 0) {
            drawEmptyMessage(g2d);
            return;
        }
 
        int width = getWidth();
        int height = getHeight();
        int padding = 30;
        int barAreaWidth = width - 2 * padding;
        int barAreaHeight = height - 2 * padding;
        int barWidth = Math.max(1, barAreaWidth / arraySize);
 
        // Draw background border
        g2d.setColor(COLOR_BORDER);
        g2d.drawRect(padding, padding, barAreaWidth, barAreaHeight);
 
        // Draw each bar
        for (int i = 0; i < arraySize; i++) {
            int barHeight = (int) ((array[i] / (double) maxValue) * barAreaHeight);
            int x = padding + i * barWidth;
            int y = padding + barAreaHeight - barHeight;
 
            // Determine color based on state
            Color barColor = COLOR_DEFAULT;
            if (sortedIndices.contains(i)) {
                barColor = COLOR_SORTED;
            } else if (comparingIndices.contains(i)) {
                barColor = COLOR_COMPARING;
            }
 
            g2d.setColor(barColor);
            g2d.fillRect(x, y, barWidth, barHeight);
 
            // Draw bar outline
            g2d.setColor(COLOR_BORDER);
            g2d.drawRect(x, y, barWidth, barHeight);
        }
 
        // Draw statistics
        drawStatistics(g2d, width, height);
    }
 
    /**
     * Draws statistics information on the panel.
     * 
     * @param g2d    The graphics object
     * @param width  Panel width
     * @param height Panel height
     */
    private void drawStatistics(Graphics2D g2d, int width, int height) {
        g2d.setColor(new Color(50, 50, 50));
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        String stats = String.format("Array Size: %d | Animation Speed: %d ms", 
                                     arraySize, animationDelay);
        g2d.drawString(stats, 30, height - 10);
    }
 
    /**
     * Draws a message when the array is empty.
     * 
     * @param g2d The graphics object
     */
    private void drawEmptyMessage(Graphics2D g2d) {
        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        String message = "Click 'Reset' to generate an array";
        FontMetrics fm = g2d.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(message)) / 2;
        int y = getHeight() / 2;
        g2d.drawString(message, x, y);
    }
}
 