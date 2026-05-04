package com.logic.building.string;

import java.util.ArrayList;
import java.util.List;

/**
 * PROBLEM STATEMENT:
 * Given a string (e.g. "a1b2c3"), reverse only the digits while
 * keeping all other characters in their original positions.
 * <p>
 * Example: "a1b2c3" -> "a3b2c1"
 */
public class DigitReverser {

  public static void main(String[] args) {
    String[] testInputs = {
        null,
        "",
        "abc",              // Case: No digits
        "123",              // Case: Only digits
        "a1b2c3",           // Case: Mixed
        "a23b78c99",        // Case: Multiple digits (Reverses individual digits)
        "1a2b3c",           // Case: Start with digit
        "!@#1$2",           // Case: Special characters
        "a 1 b 2 c"         // Case: Spaces included
    };

    for (String input : testInputs) {
      System.out.println("Input:  [" + input + "]");
      System.out.println("Result (Iterative): [" + reverseDigitsIterative(input) + "]");
      System.out.println("Result (Two-Pointer): [" + reverseDigitsTwoPointer(input) + "]");
      System.out.println("- - - - - - - - - - - - - -");
    }
  }

  /**
   * APPROACH 1: Iterative (List Collection)
   * 1. Check for Null/Blank: Return input as is.
   * 2. First Pass: Loop through string and collect all digits into a List.
   * 3. Second Pass: Loop through string again:
   *    - If digit found, append the last item from the List (using an index pointer).
   *    - If not a digit, append the character as it is.
   * <p>
   * COMPLEXITY:
   * - Time: O(n) (Two passes)
   * - Space: O(n) (Stores digits in a List + StringBuilder)
   */
  public static String reverseDigitsIterative(String input) {
    if (input == null || input.isEmpty()) {
      return input;
    }

    List<Character> digitsList = new ArrayList<>();
    for (char ch : input.toCharArray()) {
      if (Character.isDigit(ch)) digitsList.add(ch);
    }

    StringBuilder result = new StringBuilder();
    int lastDigitIndex = digitsList.size() - 1;

    for (char ch : input.toCharArray()) {
      if (Character.isDigit(ch)) {
        result.append(digitsList.get(lastDigitIndex--));
      } else {
        result.append(ch);
      }
    }
    return result.toString();
  }

  /**
   * APPROACH 2: Two-Pointer (In-place Swap)
   * 1. Check for Null/Blank: Return input as is.
   * 2. Convert to char array: To allow swapping characters.
   * 3. Set 'left' pointer at 0 and 'right' pointer at end of array.
   * 4. While left < right:
   *    - If left is not a digit, move left forward.
   *    - Else if right is not a digit, move right backward.
   *    - Else (both are digits), swap them and move both pointers.
   * <p>
   * COMPLEXITY:
   * - Time: O(n) (Single pass)
   * - Space: O(1) (Swaps in-place inside the array, excluding output)
   */
  public static String reverseDigitsTwoPointer(String input) {
    if (input == null || input.isEmpty()) {
      return input;
    }

    char[] chars = input.toCharArray();
    int left = 0;
    int right = chars.length - 1;

    while (left < right) {
      if (!Character.isDigit(chars[left])) {
        left++;
      } else if (!Character.isDigit(chars[right])) {
        right--;
      } else {
        char temp = chars[left];
        chars[left] = chars[right];
        chars[right] = temp;
        left++;
        right--;
      }
    }
    return new String(chars);
  }
}
