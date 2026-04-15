package com.sortingvisualizer.algorithms;

import com.sortingvisualizer.core.*;
import com.sortingvisualizer.ui.VisualPanel;

/**
 * Selection Sort implementation with visualization support.
 * Time Complexity: O(n²)
 * Space Complexity: O(1)
 */
public class SelectionSort implements SortingAlgorithm {

    @Override
    public String getName() {
        return "Selection Sort";
    }

    @Override
    public String getDescription() {
        return "Divides input into sorted and unsorted parts. Repeatedly finds the minimum " +
               "element from unsorted part and moves it to the beginning.";
    }

    /**
     * Performs selection sort on the array with visual feedback.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel for showing progress
     */
    @Override
    public void sort(int[] arr, VisualPanel panel) {
        int n = arr.length;

        // Outer loop for each position in sorted part
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Mark current position as being sorted
            panel.setCurrentIndex(i);

            // Find the minimum element in remaining unsorted array
            for (int j = i + 1; j < n; j++) {
                // Highlight elements being compared
                panel.setComparingIndices(minIndex, j);
                panel.sleep();

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap minimum element with current position
            if (minIndex != i) {
                ArrayUtils.swap(arr, i, minIndex);
                panel.updateArray(arr);
                panel.sleep();
            }

            // Mark this position as part of sorted portion
            panel.addSortedIndices(i);
            panel.clearHighlights();
            panel.updateArray(arr);
        }

        // Mark the last element as sorted
        panel.addSortedIndices(n - 1);
    }
    @Override
public String getTimeComplexity() {
    return "O(n²)";
}

@Override
public String getSpaceComplexity() {
    return "O(1)";
}

@Override
public String getSteps() {
    return "1. Start from first element\n" +
           "2. Find minimum in unsorted part\n" +
           "3. Swap with current position\n" +
           "4. Move boundary forward\n" +
           "5. Repeat until sorted";
}
}