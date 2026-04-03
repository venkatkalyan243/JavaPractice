package com.logic.building.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * PROBLEM STATEMENT:
 * Find the longest consecutive streak of "All Systems Go" (No 'N' in the string).
 * Example: ["YYY", "YNY", "YYY", "YYY"] -> Result: 2
 */
public class ServiceStreakTracker {

  public static void main(String[] args) {
    List<List<String>> testInputs = new ArrayList<>();
    testInputs.add(null);
    testInputs.add(new ArrayList<>());
    testInputs.add(Arrays.asList("YYY", "YNY", "YYY", "YYY", "YYY")); // Normal case
    testInputs.add(Arrays.asList("YYY", "YYY", "YNY", "YYY"));       // Break in middle
    testInputs.add(Arrays.asList("YYY", null, "YYY"));               // Null element safety
    testInputs.add(Arrays.asList("YYY", "YYY", "YYY"));              // Full streak

    for (List<String> input : testInputs) {
      System.out.println("Input : " + input);
      System.out.println("Streak: " + getMaxSuccessStreak(input));
      System.out.println("---");
    }
  }

  /**
   * APPROACH:
   * 1. GUARD: Return 0 for null/empty input.
   * 2. STATE: 'curr' tracks the running streak; 'max' tracks the record.
   * 3. LOGIC:
   *    - A "Success" is a non-null string that contains NO 'N'.
   *    - If Success: Increment 'curr', update 'max'.
   *    - If Failure: Reset 'curr' to 0.
   *
   * COMPLEXITY:
   * - Time: O(n * k) -> 'n' days, 'k' characters per string.
   * - Space: O(1) -> No extra storage used.
   */
  public static int getMaxSuccessStreak(List<String> dailyStatuses) {
    if (dailyStatuses == null || dailyStatuses.isEmpty()) return 0;

    int currStreak = 0;
    int maxStreak = 0;

    for (String status : dailyStatuses) {
      // Logic: A day is a success ONLY if it's not null and has no 'N'
      if (status != null && !status.contains("N")) {
        currStreak++;
        maxStreak = Math.max(maxStreak, currStreak);
      } else {
        // Streak broken
        currStreak = 0;
      }
    }
    return maxStreak;
  }
}
