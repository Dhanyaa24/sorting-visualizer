package com.sortingvisualizer.algorithms;

import com.sortingvisualizer.core.*;
import com.sortingvisualizer.ui.VisualPanel;

/**
 * Bubble Sort implementation with visualization support.
 * Time Complexity: O(n²)
 * Space Complexity: O(1)
 */
public class BubbleSort implements SortingAlgorithm {

    @Override
    public String getName() {
        return "Bubble Sort";
    }

    @Override
    public String getDescription() {
        return "Simple comparison-based sort that repeatedly steps through the list, " +
               "comparing adjacent elements and swapping if they are in wrong order.";
    }

    /**
     * Performs bubble sort on the array with visual feedback.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel for showing progress
     */
    @Override
    public void sort(int[] arr, VisualPanel panel) {
        int n = arr.length;
        boolean swapped;

        // Outer loop for each pass
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            // Inner loop for comparing adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                // Highlight the two elements being compared
                panel.setComparingIndices(j, j + 1);
                panel.sleep();

                // Compare and swap if necessary
                if (arr[j] > arr[j + 1]) {
                    ArrayUtils.swap(arr, j, j + 1);
                    swapped = true;
                    panel.updateArray(arr);
                }
            }

            // Mark the last element of this pass as sorted
            panel.addSortedIndices(n - i - 1);
            panel.clearHighlights();
            panel.updateArray(arr);

            // If no swaps occurred, array is already sorted
            if (!swapped) {
                // Mark remaining elements as sorted
                for (int k = 0; k <= i; k++) {
                    panel.addSortedIndices(k);
                }
                break;
            }
        }

        // Mark the first element as sorted
        panel.addSortedIndices(0);
    }
}