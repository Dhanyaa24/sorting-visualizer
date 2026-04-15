package com.sortingvisualizer.ui;
 
import com.sortingvisualizer.core.SortingAlgorithm;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
 
/**
 * ControlPanel provides the user interface for controlling the sorting visualization.
 * Contains algorithm selection, start/reset buttons, and speed control.
 */
public class ControlPanel extends JPanel {
 
    private JComboBox<String> algorithmSelector;
    private JButton startButton;
    private JButton resetButton;
    private JSlider speedSlider;
    private JLabel speedLabel;
    private JLabel statusLabel;
    
 
    // Store algorithms by name for lookup
    private Map<String, SortingAlgorithm> algorithmMap;
 
    // Callback listeners
    private Runnable onStartPressed;
    private Runnable onResetPressed;
 
    /**
     * Constructor initializing the control panel with components.
     * 
     * @param algorithms List of available sorting algorithms
     */
    public ControlPanel(List<SortingAlgorithm> algorithms) {
        this.algorithmMap = new LinkedHashMap<>();
        
        // Create map of algorithm names to objects
        for (SortingAlgorithm algo : algorithms) {
            algorithmMap.put(algo.getName(), algo);
        }
        
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
 
        // Create algorithm selector
        JPanel selectorPanel = createAlgorithmSelectorPanel();
 
        // Create control buttons panel
        JPanel buttonPanel = createButtonPanel();
 
        // Create speed control panel
        JPanel speedPanel = createSpeedControlPanel();
 
        // Create status panel
        JPanel statusPanel = createStatusPanel();
 
        // Arrange panels
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(selectorPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.CENTER);
 
        add(topPanel, BorderLayout.NORTH);
        add(speedPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
    }
 
    /**
     * Creates the algorithm selector panel with clean algorithm names.
     * 
     * @return The algorithm selector panel
     */
    private JPanel createAlgorithmSelectorPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(236, 240, 241));
 
        JLabel label = new JLabel("Algorithm:");
label.setFont(new Font("Segoe UI", Font.BOLD, 12));
panel.add(label);
 
        // Create array of algorithm names only
        String[] algorithmNames = algorithmMap.keySet().toArray(new String[0]);
        algorithmSelector = new JComboBox<>(algorithmNames);
algorithmSelector.setPreferredSize(new Dimension(150, 35));
algorithmSelector.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        algorithmSelector.setPreferredSize(new Dimension(150, 35));
        algorithmSelector.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(algorithmSelector);
 
        return panel;
    }
 
    /**
     * Creates the control buttons panel.
     * 
     * @return The button panel
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panel.setOpaque(false);
    
        // 🎨 Theme Colors
        Color PRIMARY = new Color(41, 128, 185);   // Blue
        Color SUCCESS = new Color(46, 204, 113);   // Green
        Color TEXT = Color.WHITE;
    
        // 🔹 Start Button (Green)
        startButton = new JButton("Start") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Rounded corners
                super.paintComponent(g);
                g2.dispose();
            }
    
            @Override
            public void setContentAreaFilled(boolean b) {
                // Disable default painting
            }
        };
    
        startButton.setPreferredSize(new Dimension(100, 35));
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        startButton.setBackground(SUCCESS);
        startButton.setForeground(TEXT);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder());
    
        startButton.addActionListener(e -> {
            if (onStartPressed != null) {
                startButton.setEnabled(false);
                onStartPressed.run();
            }
        });
    
        panel.add(startButton);
    
        // 🔹 Reset Button (Blue)
        resetButton = new JButton("Reset") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
                g2.dispose();
            }
    
            @Override
            public void setContentAreaFilled(boolean b) {
            }
        };
    
        resetButton.setPreferredSize(new Dimension(100, 35));
        resetButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        resetButton.setBackground(PRIMARY);
        resetButton.setForeground(TEXT);
        resetButton.setFocusPainted(false);
        resetButton.setBorder(BorderFactory.createEmptyBorder());
    
        resetButton.addActionListener(e -> {
            if (onResetPressed != null) {
                onResetPressed.run();
            }
        });
    
        panel.add(resetButton);
    
        return panel;
    }
 
    /**
     * Creates the speed control panel with slider.
     * OPTIMIZED: Range is 1-50ms for faster visualization (10-15 seconds total)
     * 
     * @return The speed control panel
     */
    private JPanel createSpeedControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBackground(new Color(236, 240, 241));
 
        JLabel speedTitle = new JLabel("Speed:");
        speedTitle.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(speedTitle);
 
        // OPTIMIZED: Speed slider with range 1-50ms (instead of 1-200ms)
        // Default 5ms gives us ~10-15 second complete demo
        speedSlider = new JSlider(SwingConstants.HORIZONTAL, 1, 50, 5);
        speedSlider.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        speedSlider.setPreferredSize(new Dimension(200, 35));
        speedSlider.setMinorTickSpacing(1);
        speedSlider.setMajorTickSpacing(10);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        speedSlider.setFont(new Font("Arial", Font.PLAIN, 10));
        panel.add(speedSlider);
 
        speedLabel = new JLabel("Fast");
        speedLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        speedLabel.setPreferredSize(new Dimension(60, 20));
        panel.add(speedLabel);
 
        return panel;
    }
 
    /**
     * Creates the status panel for displaying information.
     * 
     * @return The status panel
     */
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);
 
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        statusLabel.setForeground(new Color(100, 100, 100));
        panel.add(statusLabel);
 
        return panel;
    }
 
    /**
     * Gets the selected algorithm from the dropdown.
     * 
     * @return The selected sorting algorithm
     */
    public SortingAlgorithm getSelectedAlgorithm() {
        String selectedName = (String) algorithmSelector.getSelectedItem();
        return algorithmMap.get(selectedName);
    }
 
    /**
     * Gets the current animation speed (delay in milliseconds).
     * Range is now 1-50ms (optimized for faster visualization)
     * 
     * @return The animation delay in milliseconds
     */
    public int getAnimationSpeed() {
        return speedSlider.getValue();
    }
 
    /**
     * Enables or disables the start button.
     * 
     * @param enabled true to enable, false to disable
     */
    public void setStartButtonEnabled(boolean enabled) {
        startButton.setEnabled(enabled);
    }
 
    /**
     * Sets the status message displayed on the panel.
     * 
     * @param message The status message
     */
    public void setStatus(String message) {
        statusLabel.setText(message);
    }
 
    /**
     * Registers a callback to be executed when the Start button is pressed.
     * 
     * @param callback The callback runnable
     */
    public void setOnStartPressed(Runnable callback) {
        this.onStartPressed = callback;
    }
 
    /**
     * Registers a callback to be executed when the Reset button is pressed.
     * 
     * @param callback The callback runnable
     */
    public void setOnResetPressed(Runnable callback) {
        this.onResetPressed = callback;
    }
 
    /**
     * Gets the speed slider component for external management.
     * 
     * @return The speed slider
     */
    public JSlider getSpeedSlider() {
        return speedSlider;
    }
 
    /**
     * Disables all controls (called during sorting).
     */
    public void disableAllControls() {
        algorithmSelector.setEnabled(false);
        startButton.setEnabled(false);
        speedSlider.setEnabled(false);
    }
 
    /**
     * Enables all controls (called after sorting).
     */
    public void enableAllControls() {
        algorithmSelector.setEnabled(true);
        startButton.setEnabled(true);
        speedSlider.setEnabled(true);
    }
    public JComboBox<String> getAlgorithmSelector() {
        return algorithmSelector;
    }
    
}