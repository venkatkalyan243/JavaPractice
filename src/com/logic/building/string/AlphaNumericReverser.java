package com.logic.building.string;

import java.util.ArrayList;
import java.util.List;


// Check Jatin's Solution
/**
 * Problem Statement:
 * Given a string "a1b2c3", the output should be "a3b2c1"
 */
public class AlphaNumericReverser {

  public static void main(String[] args) {
    String[] testInputs = {
        null,
        "",
        "    ",
        "aaa",
        "111",
        "a1b2c3",
        "1a2b3c",
        "a7b8c",
        "a%n#4v5",
        "abc2 ghfkj5 uiyiyi8 werewr9",
        "a23b78c99", // Doesn't work for more than 1 digit as our logic considers characters appending.
        "123a456j345cbgh" // Doesn't work for more than 1 digit as our logic considers characters appending.
    };

    for (String input : testInputs) {
      System.out.println("Input: '" + input + "'");
      System.out.println("Output: '" + reverseOnlyNumbers(input) + "'");
      System.out.println("- - - - - - - - - - - - - -");
    }
  }

  public static String reverseOnlyNumbers(String input) {
    if (input == null || input.isBlank()) {
      return input;
    }

    char[] chars = input.toCharArray();
    List<Character> digits = new ArrayList<>();

    for (char ch : chars) {
      if (Character.isDigit(ch)) {
        digits.add(ch);
      }
    }

    int index = digits.size() - 1;

    StringBuilder reversed = new StringBuilder(input.length());

    for (char ch : chars) {
      if (Character.isDigit(ch)) {
        reversed.append(digits.get(index));
        index--;
      } else {
        reversed.append(ch);
      }
    }

    return reversed.toString();
  }
}
