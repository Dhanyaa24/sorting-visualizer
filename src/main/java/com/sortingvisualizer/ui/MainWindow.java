package com.sortingvisualizer.ui;
 
import com.sortingvisualizer.algorithms.*;
import com.sortingvisualizer.core.*;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
 
/**
 * MainWindow is the primary JFrame for the Sorting Algorithm Visualizer.
 * It manages the layout and coordinates between the visual panel and control panel.
 */
public class MainWindow extends JFrame {
 
    private VisualPanel visualPanel;
    private ControlPanel controlPanel;
    private List<SortingAlgorithm> algorithms;
    private JTextArea infoArea;
    private static final Color BACKGROUND = new Color(236, 240, 241);
private static final Color SECONDARY = new Color(52, 73, 94);
    // Sorting state
    private Thread sortingThread;
    private volatile boolean isSorting = false;
    private int[] currentArray;
    
 
    /**
     * Constructor initializing the main window.
     */
    public MainWindow() {
        setTitle("Sorting Algorithm Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setResizable(true);
 
        // Initialize algorithms
        initializeAlgorithms();
 
        // Create UI components
        visualPanel = new VisualPanel();
        controlPanel = new ControlPanel(algorithms);
        getContentPane().setBackground(BACKGROUND);
 
        // Set up layout
        setLayout(new BorderLayout(10, 10));
        infoArea = new JTextArea();
// Create styled info panel (card look)
JPanel infoPanel = new JPanel();
infoPanel.setLayout(new BorderLayout());
infoPanel.setBackground(Color.WHITE);
infoPanel.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(200, 200, 200)),
    BorderFactory.createEmptyBorder(15, 15, 15, 15)
));

// Title
JLabel title = new JLabel("Algorithm Info");
title.setFont(new Font("Segoe UI", Font.BOLD, 16));
title.setForeground(new Color(52, 73, 94));

JLabel header = new JLabel("Sorting Algorithm Visualizer", JLabel.CENTER);
header.setFont(new Font("Segoe UI", Font.BOLD, 20));
header.setForeground(SECONDARY);
header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

add(header, BorderLayout.NORTH);

// Text area
infoArea = new JTextArea();
infoArea.setEditable(false);
infoArea.setLineWrap(true);
infoArea.setWrapStyleWord(true);
infoArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
infoArea.setForeground(new Color(44, 62, 80));
infoArea.setBackground(Color.WHITE);
infoArea.setBorder(null);

// Scroll
JScrollPane scrollPane = new JScrollPane(infoArea);
scrollPane.setBorder(null);

// Add components
infoPanel.add(title, BorderLayout.NORTH);
infoPanel.add(scrollPane, BorderLayout.CENTER);

// Layout
infoPanel.setPreferredSize(new Dimension(300, 0));

add(visualPanel, BorderLayout.CENTER);
add(infoPanel, BorderLayout.EAST);
add(controlPanel, BorderLayout.SOUTH);
 
        // Set up event handlers
        setupEventHandlers();
 
        // Initialize with a random array
        resetArray();
        updateAlgorithmInfo(controlPanel.getSelectedAlgorithm());
    }
 
    /**
     * Initializes all available sorting algorithms.
     */
    private void initializeAlgorithms() {
        algorithms = new ArrayList<>();
        algorithms.add(new BubbleSort());
        algorithms.add(new SelectionSort());
        algorithms.add(new InsertionSort());
        algorithms.add(new MergeSort());
        algorithms.add(new QuickSort());
        
        // Additional advanced algorithms
        try {
            Class<?> heapSortClass = Class.forName("com.sortingvisualizer.algorithms.HeapSort");
            algorithms.add((SortingAlgorithm) heapSortClass.getDeclaredConstructor().newInstance());
        } catch (Exception e) {
            System.err.println("HeapSort not available: " + e.getMessage());
        }
        
        try {
            Class<?> shellSortClass = Class.forName("com.sortingvisualizer.algorithms.ShellSort");
            algorithms.add((SortingAlgorithm) shellSortClass.getDeclaredConstructor().newInstance());
        } catch (Exception e) {
            System.err.println("ShellSort not available: " + e.getMessage());
        }
    }
 
    /**
     * Sets up event handlers for the control panel.
     */
    private void setupEventHandlers() {
        // Start button handler
        controlPanel.setOnStartPressed(this::startSorting);
 
        // Reset button handler
        controlPanel.setOnResetPressed(this::resetArray);
 
        // Speed slider handler - update animation delay in real-time
        controlPanel.getSpeedSlider().addChangeListener(e -> {
            int speed = controlPanel.getAnimationSpeed();
            visualPanel.setAnimationDelay(speed);
            
            // Show estimated time based on array size and speed
            int arraySize = currentArray != null ? currentArray.length : 50;
            double estimatedSeconds = (speed * arraySize * Math.log(arraySize) / Math.log(2)) / 1000.0;
            controlPanel.setStatus(String.format("Speed: %dms | Est. Time: %.1fs", speed, estimatedSeconds));

        });
        // Algorithm selection listener (NEW)
controlPanel.getAlgorithmSelector().addActionListener(e -> {
    SortingAlgorithm algo = controlPanel.getSelectedAlgorithm();
    updateAlgorithmInfo(algo);
});
    }
    private void updateAlgorithmInfo(SortingAlgorithm algo) {
        String text = "Algorithm: " + algo.getName() + "\n\n" +
                      "Description:\n" + algo.getDescription() + "\n\n" +
                      "Steps:\n" + algo.getSteps() + "\n\n" +
                      "Time Complexity: " + algo.getTimeComplexity() + "\n" +
                      "Space Complexity: " + algo.getSpaceComplexity();
    
        infoArea.setText(text);
    }
 
    /**
     * Starts the sorting process in a separate thread to keep UI responsive.
     */
    private void startSorting() {
        if (isSorting) {
            return;
        }
 
        isSorting = true;
        controlPanel.disableAllControls();
        controlPanel.setStatus("Sorting in progress...");
 
        // Make a copy of the current array for sorting
        currentArray = ArrayUtils.copy(visualPanel.getArray());
 
        // Create and start sorting thread
        sortingThread = new Thread(() -> {
            try {
                long startTime = System.currentTimeMillis();
                
                SortingAlgorithm selectedAlgorithm = controlPanel.getSelectedAlgorithm();
                
                // Set animation speed
                visualPanel.setAnimationDelay(controlPanel.getAnimationSpeed());
 
                // Clear previous highlights
                visualPanel.clearHighlights();
 
                // Execute the sorting algorithm
                selectedAlgorithm.sort(currentArray, visualPanel);
 
                // Mark all elements as sorted
                visualPanel.updateArray(currentArray);
                int[] allIndices = new int[currentArray.length];
                for (int i = 0; i < currentArray.length; i++) {
                    allIndices[i] = i;
                }
                visualPanel.addSortedIndices(allIndices);
 
                long endTime = System.currentTimeMillis();
                double totalSeconds = (endTime - startTime) / 1000.0;
 
                SwingUtilities.invokeLater(() -> {
                    controlPanel.setStatus(String.format(
                        "✓ %s completed in %.2f seconds! | Array Size: 50", 
                        selectedAlgorithm.getName(), totalSeconds));
                });
 
            } finally {
                isSorting = false;
                SwingUtilities.invokeLater(() -> {
                    controlPanel.enableAllControls();
                    controlPanel.setStartButtonEnabled(true);
                });
            }
        });
 
        sortingThread.start();
    }
 
    /**
     * Resets the visualization with a new random array.
     * OPTIMIZED: Uses 50 elements and 5ms default for 10-15 second complete demo
     */
    private void resetArray() {
        // Cancel any ongoing sorting
        if (isSorting) {
            isSorting = false;
            if (sortingThread != null && sortingThread.isAlive()) {
                sortingThread.interrupt();
                try {
                    sortingThread.join(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
 
        // OPTIMIZED: Generate array with 50 elements (instead of 100) for faster visualization
        int[] newArray = ArrayUtils.generateRandomArray(50, 300);
        currentArray = newArray;
        visualPanel.setArray(newArray);
 
        // Reset UI state
        controlPanel.enableAllControls();
        controlPanel.setStartButtonEnabled(true);
        
        // OPTIMIZED: Set default speed to 5ms (instead of 50ms) for 10-15 second demos
        controlPanel.getSpeedSlider().setValue(5);
        visualPanel.setAnimationDelay(5);
        
        controlPanel.setStatus("Ready to sort! Array: 50 elements | Speed: 5ms");
 
        visualPanel.clearHighlights();
        visualPanel.repaint();
    }
}