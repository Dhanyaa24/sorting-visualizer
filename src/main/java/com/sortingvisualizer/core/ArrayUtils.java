package com.sortingvisualizer.core;

import java.util.Random;

/**
 * Utility class for array operations and data generation.
 */
public class ArrayUtils {

    private static final Random random = new Random();

    /**
     * Generates a random array of integers with values between 10 and maxValue.
     * 
     * @param size     The size of the array
     * @param maxValue The maximum value for array elements
     * @return A randomly generated array
     */
    public static int[] generateRandomArray(int size, int maxValue) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(maxValue - 10 + 1) + 10;
        }
        return arr;
    }

    /**
     * Swaps two elements in an array.
     * 
     * @param arr The array
     * @param i   Index of first element
     * @param j   Index of second element
     */
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * Copies an array.
     * 
     * @param arr The array to copy
     * @return A copy of the array
     */
    public static int[] copy(int[] arr) {
        int[] copy = new int[arr.length];
        System.arraycopy(arr, 0, copy, 0, arr.length);
        return copy;
    }

    /**
     * Checks if an array is sorted in ascending order.
     * 
     * @param arr The array to check
     * @return true if array is sorted, false otherwise
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
}