package com.sortingvisualizer;

import com.sortingvisualizer.ui.MainWindow;

/**
 * Improved entry point for the Sorting Algorithm Visualizer.
 * Uses optimized components for faster sorting (10-15 seconds).
 * 
 * Key improvements:
 * 1. Algorithm names displayed in dropdown (not full package paths)
 * 2. Default animation speed optimized to 5ms
 * 3. Array size reduced to 50 elements for faster visualization
 * 4. Rendering optimized for speed
 * 5. Estimated time calculation provided
 */
public class SortingVisualizerApp {

    public static void main(String[] args) {
        // Schedule GUI creation on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        });
    }
}