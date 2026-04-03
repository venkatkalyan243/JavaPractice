package com.logic.building.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PROBLEM STATEMENT:
 * Filter a list to return only numbers whose first digit is '1'.
 * Must handle: Nulls, Negative numbers (e.g., -15), and Integer limits.
 */
public class ListNumberFilter {

  public static void main(String[] args) {
    List<List<Integer>> testInputs = new ArrayList<>();
    testInputs.add(null);                               // Case 1: Null input list
    testInputs.add(new ArrayList<>());                  // Case 2: Empty list
    testInputs.add(Arrays.asList(1, 22, 32, null, 123));// Case 3: Mixed nulls and positives
    testInputs.add(Arrays.asList(-1, -12, 19, -20));    // Case 4: Negatives (Should catch -1, -12)
    testInputs.add(Arrays.asList(0, 1, 10, 100));       // Case 5: Boundaries
    testInputs.add(Arrays.asList(Integer.MAX_VALUE));   // Case 6: 2147483647 (Starts with 2)
    testInputs.add(Arrays.asList(Integer.MIN_VALUE));   // Case 7: -2147483648 (Starts with 2)

    for (List<Integer> inputList : testInputs) {
      System.out.println("Input  : " + inputList);
      System.out.println("Output : " + filterNumbers(inputList));
      System.out.println("-----------------------------------");
    }
  }

  /**
   * APPROACH:
   * 1. NULL-SAFETY: Return empty list if input is null to avoid crashes.
   * 2. STREAM & FILTER:
   *    - Skip null elements.
   *    - Use math (division) to find the leading digit.
   * 3. COLLECT: Return results in a new list.
   *
   * TIME COMPLEXITY: O(n * d)
   * -> n = list size, d = number of digits in the largest number (max 10 for int).
   *
   * SPACE COMPLEXITY: O(n)
   * -> To store and return the filtered list.
   */
  public static List<Integer> filterNumbers(List<Integer> inputList) {
    if (inputList == null) return new ArrayList<>();

    return inputList.stream()
        .filter(num -> num != null && getFirstDigit(num) == 1)
        .collect(Collectors.toList());
  }

  /**
   * MATH HELPER:
   * - Convert to 'long' and use Math.abs() to handle Integer.MIN_VALUE overflow.
   * - Repeatedly divide by 10 until only the first digit remains.
   */
  private static int getFirstDigit(int n) {
    // Cast to long because Math.abs(Integer.MIN_VALUE) overflows an int
    long num = Math.abs((long) n);

    // Keep stripping the last digit until one digit is left
    while (num >= 10) {
      num /= 10;
    }
    return (int) num;
  }
}
