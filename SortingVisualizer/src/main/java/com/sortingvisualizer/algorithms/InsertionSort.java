package com.sortingvisualizer.algorithms;

import com.sortingvisualizer.core.*;
import com.sortingvisualizer.ui.VisualPanel;

/**
 * Insertion Sort implementation with visualization support.
 * Time Complexity: O(n²) worst case, O(n) best case
 * Space Complexity: O(1)
 */
public class InsertionSort implements SortingAlgorithm {

    @Override
    public String getName() {
        return "Insertion Sort";
    }

    @Override
    public String getDescription() {
        return "Builds the final sorted array one item at a time. Takes each element " +
               "and inserts it into its correct position within the sorted portion.";
    }

    /**
     * Performs insertion sort on the array with visual feedback.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel for showing progress
     */
    @Override
    public void sort(int[] arr, VisualPanel panel) {
        int n = arr.length;

        // Start from second element (first element is already sorted)
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Highlight the current element being inserted
            panel.setComparingIndices(i);
            panel.sleep();

            // Shift elements greater than key one position ahead
            while (j >= 0 && arr[j] > key) {
                // Highlight elements being compared
                panel.setComparingIndices(j, i);
                panel.sleep();

                arr[j + 1] = arr[j];
                panel.updateArray(arr);
                panel.sleep();

                j--;
            }

            // Insert the key at its correct position
            arr[j + 1] = key;
            panel.updateArray(arr);

            // Mark sorted portion (elements 0 to i are now sorted)
            int[] sortedIndices = new int[i + 1];
            for (int k = 0; k <= i; k++) {
                sortedIndices[k] = k;
            }
            panel.clearHighlights();
            panel.addSortedIndices(sortedIndices);
            panel.sleep();
        }

        // Ensure all elements are marked as sorted
        int[] allIndices = new int[n];
        for (int i = 0; i < n; i++) {
            allIndices[i] = i;
        }
        panel.clearHighlights();
        panel.addSortedIndices(allIndices);
    }
}