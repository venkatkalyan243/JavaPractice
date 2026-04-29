package com.logic.building.array;

import java.util.Arrays;

/**
 * PROBLEM STATEMENT:
 * Given an array, move all zeroes to the end and sort all non-zero elements.
 * <p>
 * Example: {1, 3, 0, 4, 5, 0, 2, 0} -> {1, 2, 3, 4, 5, 0, 0, 0}
 */
public class ArrayZeroShifter {

  public static void main(String[] args) {
    int[][] tests = {
        {1, 3, 0, 4, 5, 0, 2, 0},
        {0, 0, 0},          // Edge: All zeros
        {5, 2, 1},          // Edge: No zeros
        {},                 // Edge: Empty array
        {0, 1, 0, 3, 12}    // Mixed
    };

    for (int[] test : tests) {
      System.out.println("Input: " + Arrays.toString(test));
      moveZeroesAndSort(test);
      System.out.println("Result: " + Arrays.toString(test));
    }
  }

  /**
   * APPROACH:
   * 1. Shift Non-Zeroes: Use a 'writeIndex' to move all non-zero elements
   *    to the front of the array.
   * 2. Fill Zeros: Fill the remaining positions from 'writeIndex' to
   *    the end of the array with 0.
   * 3. Sort Sub-range: Sort only the portion from index 0 to 'writeIndex'
   *    using the built-in optimized sort.
   * <p>
   * COMPLEXITY:
   * - Time: O(N log N) due to the sorting step. The shifting is O(N).
   * - Space: O(log N) for the internal sorting stack.
   */
  public static void moveZeroesAndSort(int[] nums) {
    if (nums == null || nums.length == 0) {
      return;
    }

    int writeIndex = 0;

    // Step 1: Move non-zeroes forward
    for (int val : nums) {
      if (val != 0) {
        nums[writeIndex++] = val;
      }
    }

    // Step 2: Fill the rest with zeros
    for (int i = writeIndex; i < nums.length; i++) {
      nums[i] = 0;
    }

    // Step 3: Sort only the non-zero part
    // Important: Sort only from 0 to writeIndex (the non-zeroes)
    Arrays.sort(nums, 0, writeIndex);
  }
}
