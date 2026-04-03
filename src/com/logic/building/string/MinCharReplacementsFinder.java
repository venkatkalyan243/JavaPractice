package com.logic.building.string;

/**
 * PROBLEM STATEMENT:
 * Given a list of words, find the minimum character replacements needed per word
 * so that no two adjacent characters are identical.
 *
 * Example:
 * "aaaa" -> 2 replacements (Change the 2nd and 4th 'a')
 * "abaaaba" -> 1 replacement (Change the middle 'a' in the 'aaa' sequence)
 */
public class MinCharReplacementsFinder {

  public static void main(String[] args) {
    String[] words = {
        null, "", "   ",      // Edge: Null, empty, and spaces
        "a", "aa", "aaa",     // Basic: Single, double, triple
        "aaaa", "aaaaa",      // Basic: Even vs Odd lengths
        "abab", "abaaaba",    // Mixed: No repeats vs hidden repeats
        "aabbcc"              // Mixed: Multiple separate pairs
    };

    int[] results = getMinCharReplacements(words);

    for (int i = 0; i < words.length; i++) {
      System.out.println("Input: [" + words[i] + "] -> Output: " + results[i]);
    }
  }

  /**
   * APPROACH:
   * 1. Initialize an integer array 'results' of the same length as the input.
   * 2. Loop through each word in the input array:
   *    - If word is null or length < 2, set count to 0 (no neighbors to compare).
   *    - Use a pointer (idx) starting at 1 to compare with the previous character (idx-1).
   *    - If characters match:
   *        a) Increment the replacement count.
   *        b) Jump the pointer by 2 (effectively "replacing" the current char
   *           with a unique one so it doesn't match the next neighbor).
   *    - If they don't match:
   *        a) Move the pointer by 1.
   * 3. Store the final count for that word in the results array.
   *
   * COMPLEXITY:
   * - Time: O(n x m), where 'n' is the number of words and 'm' is the max length.
   * - Space: O(n), returns an array of results for all input words.
   */
  public static int[] getMinCharReplacements(String[] words) {
    if (words == null) {
      return new int[0];
    }

    int[] results = new int[words.length];

    for (int i = 0; i < words.length; i++) {
      String word = words[i];

      // Edge Case: Nulls or single characters cannot have adjacent duplicates
      if (word == null || word.length() < 2) {
        results[i] = 0;
        continue;
      }

      int count = 0;
      int idx = 1;

      while (idx < word.length()) {
        if (word.charAt(idx) == word.charAt(idx - 1)) {
          count++;
          idx += 2; // Jump over the "replaced" character
        } else {
          idx += 1; // Normal step
        }
      }
      results[i] = count;
    }

    return results;
  }
}
