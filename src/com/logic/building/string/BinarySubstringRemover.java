package com.logic.building.string;

/**
 * PROBLEM STATEMENT:
 * Given a binary string (e.g. "10010101"), remove all occurrences of "10".
 * If removing "10" creates a new "10", that must also be removed.
 * <p>
 * Example: "1100" -> Remove middle "10" -> "10" -> Remove "10" -> ""
 */
public class BinarySubstringRemover {

  public static void main(String[] args) {
    String[] testInputs = {
        null,               // Edge: Null
        "1",                // Edge: Too short
        "1a2b",             // Edge: Invalid binary
        "1100",             // Edge: Cascading removals
        "000111",           // Case: No "10" present
        "1010101",          // Case: Multiple "10"s
        "10010101"          // Standard: Problem statement example
    };

    for (String input : testInputs) {
      System.out.println("Input:  [" + input + "]");
      System.out.println("Output: [" + removeBinaryPattern(input) + "]");
      System.out.println("- - - - - - - - -");
    }
  }

  /**
   * APPROACH:
   * 1. Use StringBuilder as a Stack to track characters we want to keep.
   * 2. Loop through each character 'ch' of the input:
   *    - Validation: If 'ch' isn't '0' or '1', return error.
   *    - Match Found: If 'ch' is '0' AND the top of our stack is '1',
   *      it's a "10" pattern -> Pop/Delete the '1' from stack.
   *    - No Match: Otherwise, push/append 'ch' to the stack.
   * <p>
   * COMPLEXITY:
   * - Time: O(n), each character is visited once and added/removed once.
   * - Space: O(n), to store the result in StringBuilder.
   */
  public static String removeBinaryPattern(String input) {
    if (input == null || input.isEmpty()) {
      return input;
    }

    StringBuilder stack = new StringBuilder(input.length());

    for (char ch : input.toCharArray()) {
      // 1. Validation
      if (ch != '1' && ch != '0') {
        return "Invalid Input: Not binary";
      }

      int lastIdx = stack.length() - 1;

      // 2. Peek and Remove logic
      if (stack.length() > 0 && stack.charAt(lastIdx) == '1' && ch == '0') {
        // Found a "10" pattern! Remove the '1' and don't add the '0'
        stack.deleteCharAt(lastIdx);
      } else {
        // No "10" formed, keep the character
        stack.append(ch);
      }
    }

    return stack.toString();
  }
}
