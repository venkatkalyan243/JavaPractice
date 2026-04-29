package com.logic.building.string;

/**
 * PROBLEM STATEMENT:
 * Given a string containing letters, numbers, and special characters,
 * 1. Remove all special characters (keep only alphabets and whitespace).
 * 2. Calculate the sum of all individual digits found in the string.
 * 3. Return a string formatted as "CleanedText Sum".
 * <p>
 * Example: "r@a56vi ku$%mar67" -> "ravi kumar 24"
 */
public class AlphanumericSummer {

  public static void main(String[] args) {
    String[] testInputs = {
        null,               // Edge: Null input
        "",                 // Edge: Empty string
        "   ",              // Edge: Only whitespace
        "123",              // Edge: Only numbers (sum should be 6)
        "!@#$",             // Edge: Only special characters (returns empty)
        "a1b2",             // Mixed: Simple alphanumeric
        "r@a56vi ku$%mar67" // Standard: Full example from problem
    };

    for (String input : testInputs) {
      System.out.println("Input:  [" + input + "]");
      System.out.println("Output: [" + processStringAndSum(input) + "]");
      System.out.println("- - - - - - - - - - - - - - - -");
    }
  }

  /**
   * APPROACH:
   * 1. Check for Null/Empty: Return as-is.
   * 2. Loop & Categorize:
   *    - Letters/Spaces -> Keep in StringBuilder.
   *    - Digits -> Add to a running total.
   *    - Special Chars -> Ignore.
   * 3. Combine:
   *    - If no numbers were found, just return the text.
   *    - If text is empty (only numbers were found), return the sum as a string.
   *    - If text exists, append " " + sum.
   * <p>
   * COMPLEXITY:
   * - Time: O(n), where 'n' is string length (single pass).
   * - Space: O(n), to store the cleaned string.
   */
  public static String processStringAndSum(String input) {
    if (input == null || input.isEmpty()) {
      return input;
    }

    StringBuilder textPart = new StringBuilder();
    int runningSum = 0;
    boolean hasDigits = false; // Flag to track if we actually found any numbers

    for (char c : input.toCharArray()) {
      if (Character.isLetter(c) || c == ' ') {
        textPart.append(c);
      } else if (Character.isDigit(c)) {
        runningSum += Character.getNumericValue(c);
        hasDigits = true;
      }
    }

    // SCENARIO 1: No numbers found (return "ravi")
    if (!hasDigits) {
      return textPart.toString();
    }

    // SCENARIO 2: Only numbers found (return "24")
    if (textPart.length() == 0) {
      return String.valueOf(runningSum);
    }

    // SCENARIO 3: Both text and numbers found (return "ravi 24")
    return textPart.toString() + " " + runningSum;
  }
}
