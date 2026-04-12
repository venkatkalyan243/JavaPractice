package com.logic.building.string;

/**
 * Problem Statement:
 * Given a binary string (e.g. "10010101")
 * remove all the substrings of "10" from it.
 * Input: "10010101"
 * Output: "01"
 */
public class BinarySubstringRemover {

  public static void main(String[] args) {
    String[] testInputs = {
        null,
        "1",
        "1a2b3c",
        "10",
        "11",
        "10010101",
        "1010101",
        "01010101"
    };

    for (String input : testInputs) {
      System.out.println("Input: " + input);
      System.out.println("Output: " + removeSubstring(input));
      System.out.println("- - - - - - - - -");
    }

  }

  public static String removeSubstring (String input) {
    if (input == null || input.length() < 2) {
      return input;
    }

    StringBuilder filteredStr = new StringBuilder(input.length());

    for (char ch : input.toCharArray()) {
      int len = filteredStr.length();

      if (ch != '1' && ch != '0') {
        return "Invalid Input. Given string is not binary.";
      } else if (len > 0 && filteredStr.charAt(len - 1) == '1' && ch == '0') {
        filteredStr.deleteCharAt(len - 1);
      } else {
        filteredStr.append(ch);
      }
    }

    return filteredStr.toString();
  }
}
