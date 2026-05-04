package com.logic.building.list;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Utility class to find common elements between two lists of strings.
 *
 * <p><b>How this works (quick revision overview):</b>
 * <ul>
 *   <li>Handles both iterative and Stream-based implementations for comparison.</li>
 *   <li>Uses a Set to store common elements to avoid duplicates.</li>
 *   <li>Includes input validation to safely handle null or empty lists.</li>
 * </ul>
 */
public class CommonElementFinder {

  public static void main(String[] args) {
    List<String> list1 = new ArrayList<>(Arrays.asList("One", "How", "Ten", "Three", "One"));
    List<String> list2 = new ArrayList<>(Arrays.asList("Two", "Ten", "How", "One"));

    System.out.println("List 1: " + list1);
    System.out.println("List 2: " + list2);
    System.out.println("Common Elements (Iterative): " + findCommonElementsIterative(list1, list2));
    System.out.println("Common Elements (Stream): " + findCommonElementsStream(list1, list2));
  }

  /**
   * Finds the common elements between two lists using a nested-loop (iterative) approach.
   *
   * <p><b>How it works (step-by-step for revision):</b>
   * <ol>
   *   <li><b>Step 1: Input validation</b> – If either list is null or empty, return an empty set.</li>
   *   <li><b>Step 2: Outer loop</b> – Iterate through each element of the first list.</li>
   *   <li><b>Step 3: Inner loop</b> – For each element in the first list, scan the second list.</li>
   *   <li><b>Step 4: Matching logic</b> – If an element from list1 equals one from list2, add it to a HashSet (avoids duplicates).</li>
   *   <li><b>Step 5: Return</b> – After both loops finish, return the set of common elements.</li>
   * </ol>
   *
   * <p><b>Time Complexity:</b> O(m × n) (nested iteration)<br>
   * <b>Space Complexity:</b> O(min(m, n)) (for the result set)</p>
   */
  public static Set<String> findCommonElementsIterative(List<String> list1, List<String> list2) {
    Set<String> commonElements = new HashSet<>();

    if (list1 == null || list2 == null || list1.isEmpty() || list2.isEmpty()) {
      return commonElements;
    }

    for (String first : list1) {
      for (String second : list2) {
        if (first.equals(second)) {
          commonElements.add(first);
        }
      }
    }

    return commonElements;
  }

  /**
   * Finds common elements between two lists using Java Streams.
   *
   * <p><b>How it works (step-by-step for revision):</b>
   * <ol>
   *   <li><b>Step 1:</b> Validate input – return empty set if either list is null or empty.</li>
   *   <li><b>Step 2:</b> Convert the second list into a HashSet for O(1) lookup time.</li>
   *   <li><b>Step 3:</b> Stream through the first list, keeping only elements that exist in the set.</li>
   *   <li><b>Step 4:</b> Collect the result into a Set to remove duplicates.</li>
   * </ol>
   *
   * <p><b>Time Complexity:</b> O(m + n) (linear in both lists)<br>
   * <b>Space Complexity:</b> O(n) (set for fast lookup)</p>
   */
  public static Set<String> findCommonElementsStream(List<String> list1, List<String> list2) {
    if (list1 == null || list2 == null || list1.isEmpty() || list2.isEmpty()) {
      return new HashSet<>();
    }

    // Time Complexity: O(n)
    // Space Complexity: O(n)
    Set<String> lookup = new HashSet<>(list2);

    // Time Complexity: O(m)
    // Space Complexity: O(min(m, n))
    return list1.stream()
        .filter(lookup::contains)
        .collect(Collectors.toSet());
  }

  // Note:
  // list1.retainAll(list2) is the simplest built-in option but mutates list1 and doesn’t preserve its original state.
}
