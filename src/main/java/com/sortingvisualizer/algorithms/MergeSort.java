package com.sortingvisualizer.algorithms;

import com.sortingvisualizer.core.*;
import com.sortingvisualizer.ui.VisualPanel;

/**
 * Merge Sort implementation with visualization support.
 * Time Complexity: O(n log n) in all cases
 * Space Complexity: O(n)
 */
public class MergeSort implements SortingAlgorithm {

    private int[] tempArray;

    @Override
    public String getName() {
        return "Merge Sort";
    }

    @Override
    public String getDescription() {
        return "Divide-and-conquer algorithm that divides the array in half, recursively " +
               "sorts each half, then merges the sorted halves back together.";
    }

    /**
     * Performs merge sort on the array with visual feedback.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel for showing progress
     */
    @Override
    public void sort(int[] arr, VisualPanel panel) {
        tempArray = new int[arr.length];
        mergeSort(arr, panel, 0, arr.length - 1);
    }

    /**
     * Recursively divides the array and initiates merging.
     * 
     * @param arr   The array to sort
     * @param panel The visual panel
     * @param left  Left boundary
     * @param right Right boundary
     */
    private void mergeSort(int[] arr, VisualPanel panel, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Recursively sort left half
            mergeSort(arr, panel, left, mid);

            // Recursively sort right half
            mergeSort(arr, panel, mid + 1, right);

            // Merge the sorted halves
            merge(arr, panel, left, mid, right);
        }
    }

    /**
     * Merges two sorted subarrays into one sorted array.
     * 
     * @param arr   The array
     * @param panel The visual panel
     * @param left  Left boundary
     * @param mid   Middle boundary
     * @param right Right boundary
     */
    private void merge(int[] arr, VisualPanel panel, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        // Merge elements from left and right subarrays
        while (i <= mid && j <= right) {
            // Highlight elements being compared
            panel.setComparingIndices(i, j);
            panel.sleep();

            if (arr[i] <= arr[j]) {
                tempArray[k++] = arr[i++];
            } else {
                tempArray[k++] = arr[j++];
            }
        }

        // Copy remaining elements from left subarray
        while (i <= mid) {
            tempArray[k++] = arr[i++];
        }

        // Copy remaining elements from right subarray
        while (j <= right) {
            tempArray[k++] = arr[j++];
        }

        // Copy merged elements back to original array
        for (int x = left; x <= right; x++) {
            arr[x] = tempArray[x];
            panel.updateArray(arr);
        }

        // Mark merged section as sorted
        int[] mergedIndices = new int[right - left + 1];
        for (int x = 0; x < mergedIndices.length; x++) {
            mergedIndices[x] = left + x;
        }
        panel.addSortedIndices(mergedIndices);
        panel.sleep();
    }
    @Override
public String getTimeComplexity() {
    return "O(n log n)";
}

@Override
public String getSpaceComplexity() {
    return "O(n)";
}

@Override
public String getSteps() {
    return "1. Divide array into two halves\n" +
           "2. Recursively sort each half\n" +
           "3. Compare elements from both halves\n" +
           "4. Merge them in sorted order\n" +
           "5. Repeat until fully sorted";
}
}