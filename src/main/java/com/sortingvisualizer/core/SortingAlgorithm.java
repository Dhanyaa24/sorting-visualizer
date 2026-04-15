package com.sortingvisualizer.core;

import com.sortingvisualizer.ui.VisualPanel;

/**
 * Common interface for all sorting algorithms.
 * Each algorithm implementation must follow this contract.
 */
public interface SortingAlgorithm {

    /**
     * Sorts the array while providing visual feedback through the panel.
     * 
     * @param arr    The array to be sorted
     * @param panel  The visual panel to display the sorting progress
     */
    void sort(int[] arr, VisualPanel panel);

    /**
     * Returns the name of the sorting algorithm.
     * 
     * @return The name of the algorithm
     */
    String getName();

    /**
     * Returns a brief description of the algorithm.
     * 
     * @return Algorithm description
     */
    String getDescription();
    String getTimeComplexity();
    String getSpaceComplexity();
    String getSteps();
}