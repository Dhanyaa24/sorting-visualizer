package com.sortingvisualizer.algorithms;

import com.sortingvisualizer.core.*;
import com.sortingvisualizer.ui.VisualPanel;

/**
 * Quick Sort implementation with visualization support.
 * Time Complexity: O(n log n) average, O(n²) worst case
 * Space Complexity: O(log n) due to recursion
 */
public class QuickSort implements SortingAlgorithm {

    @Override
    public String getName() {
        return "Quick Sort";
    }

    @Override
    public String getDescription() {
        return "Divide-and-conquer algorithm that selects a pivot element and partitions " +
               "the array around it, then recursively sorts the resulting subarrays.";
    }

    /**
     * Performs quick sort on the array with visual feedback.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel for showing progress
     */
    @Override
    public void sort(int[] arr, VisualPanel panel) {
        quickSort(arr, panel, 0, arr.length - 1);
    }

    /**
     * Recursively partitions and sorts the array.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel
     * @param low   Lower boundary
     * @param high  Upper boundary
     */
    private void quickSort(int[] arr, VisualPanel panel, int low, int high) {
        if (low < high) {
            // Partition and get pivot index
            int pivotIndex = partition(arr, panel, low, high);

            // Recursively sort left partition
            quickSort(arr, panel, low, pivotIndex - 1);

            // Recursively sort right partition
            quickSort(arr, panel, pivotIndex + 1, high);
        } else if (low >= 0 && low < arr.length) {
            // Mark single element as sorted
            panel.addSortedIndices(low);
        }
    }

    /**
     * Partitions the array around a pivot element.
     * Uses the Lomuto partition scheme.
     * 
     * @param arr   The array
     * @param panel The visual panel
     * @param low   Lower boundary
     * @param high  Upper boundary
     * @return The pivot index
     */
    private int partition(int[] arr, VisualPanel panel, int low, int high) {
        // Select rightmost element as pivot
        int pivot = arr[high];
        panel.setComparingIndices(high);
        panel.sleep();

        int i = low - 1;

        // Rearrange array so that elements smaller than pivot are on left
        for (int j = low; j < high; j++) {
            // Highlight elements being compared
            panel.setComparingIndices(j, high);
            panel.sleep();

            if (arr[j] < pivot) {
                i++;
                ArrayUtils.swap(arr, i, j);
                panel.updateArray(arr);
                panel.sleep();
            }
        }

        // Place pivot in its correct position
        ArrayUtils.swap(arr, i + 1, high);
        panel.updateArray(arr);
        panel.sleep();

        // Mark pivot as sorted
        panel.addSortedIndices(i + 1);

        return i + 1;
    }
    @Override
public String getTimeComplexity() {
    return "Best: O(n log n), Worst: O(n²)";
}

@Override
public String getSpaceComplexity() {
    return "O(log n)";
}

@Override
public String getSteps() {
    return "1. Choose a pivot element\n" +
           "2. Place smaller elements on left\n" +
           "3. Place larger elements on right\n" +
           "4. Put pivot in correct position\n" +
           "5. Recursively sort left and right";
}
}