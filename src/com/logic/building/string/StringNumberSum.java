package com.logic.building.string;

/**
 * Problem Statement:
 * Given a string "r@56vi ku$%mar67",
 * remove all special characters (except whitespace)
 * and add the numbers and print the sum at the end after a whitespace.
 *
 * Input: "r@56vi ku$%mar67"
 * Output: "rvi kumar 24"
 */
public class StringNumberSum {

  public static void main(String[] args) {
    String[] testInputs = {
        null,
        "",
        "   ",
        "a",
        "1",
        "a%1",
        "r@56vi ku$%mar67"
    };

    for (String input : testInputs) {
      System.out.println("Input: '" + input + "'");
      System.out.println("Output: '" + stripSpecialCharacters(input) + "'");
      System.out.println("- - - - - - - - - - - - - - - -");
    }
  }

  public static String stripSpecialCharacters(String input) {
    if (input == null || input.isBlank()) {
      return input;
    }

    StringBuilder filteredString = new StringBuilder(input.length());
    int numericSum = 0;

    for (char ch : input.toCharArray()) {
      if (Character.isAlphabetic(ch) || ch == ' ') {
        filteredString.append(ch);
      } else if (Character.isDigit(ch)) {
        numericSum += Character.getNumericValue(ch);
      }
    }

    if (numericSum == 0) {
      return filteredString.toString();
    } else if (filteredString.toString().isEmpty()) {
      return filteredString.toString() + numericSum;
    }

    return filteredString.toString() + " " + numericSum;
  }
}
