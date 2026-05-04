package com.logic.building.linkedlist;

/**
 * Demonstrates basic linked list operations such as:
 * <ul>
 *   <li>Creating a linked list</li>
 *   <li>Traversing and printing nodes</li>
 *   <li>Reversing the linked list</li>
 * </ul>
 *
 * <p>This class focuses on logic building, not on library-based implementations.</p>
 */
public class LinkedListOperations {

  public static void main(String[] args) {
    // Create a linked list: 10 -> 20 -> 30 -> 40
    ListNode head = createLinkedList();

    System.out.println("Original Linked List:");
    printLinkedList(head);

    System.out.println("Reversed Linked List:");
    ListNode reversedHead = reverseLinkedList(head);
    printLinkedList(reversedHead);
  }

  /**
   * Creates a sample linked list for testing.
   *
   * @return head node of the list: 10 -> 20 -> 30 -> 40
   */
  public static ListNode createLinkedList() {
    ListNode head = new ListNode(10);
    head.setNext(new ListNode(20));
    head.getNext().setNext(new ListNode(30));
    head.getNext().getNext().setNext(new ListNode(40));
    return head;
  }

  /**
   * Prints all elements of a linked list starting from the given node.
   * Each element is printed in order, separated by a space.
   * <p>If the list is empty, it prints "List is empty".</p>
   *
   * @param node the starting node (head) of the linked list
   */
  public static void printLinkedList(ListNode node) {
    if (node == null) {
      System.out.println("List is empty.");
      return;
    }
    while (node != null) {
      System.out.print(node.getData() + " ");
      node = node.getNext();
    }
    System.out.println();
  }

  /**
   * Reverses a singly linked list and returns the new head node.
   *
   * <p><b>How this method works — step by step:</b></p>
   * <ol>
   *   <li>Use three pointers: {@code prev}, {@code current}, and {@code next}.</li>
   *   <li>Initially, {@code prev = null} and {@code current = head}.</li>
   *   <li>Iterate through the list:
   *   <ul>
   *     <li>Store {@code next = current.next} to remember the next node.</li>
   *     <li>Reverse the link by setting {@code current.next = prev}.</li>
   *     <li>Move {@code prev} one step forward to {@code current}.</li>
   *     <li>Move {@code current} one step forward to {@code next}.</li>
   *   </ul>
   *   <li>When the loop ends, {@code prev} will point to the new head.</li>
   * </ol>
   *
   * <p><b>Conceptually:</b> We reverse the pointers between nodes one by one
   * until all arrows “flip” direction. The last node becomes the new head.</p>
   *
   * <p><b>Complexity Analysis:</b><br>
   * Time Complexity: O(n) — each node is visited once.<br>
   * Space Complexity: O(1) — only a few extra pointer variables are used.</p>
   *
   * @param head the head of the original linked list
   * @return the new head of the reversed linked list
   */
  public static ListNode reverseLinkedList(ListNode head) {
    ListNode prev = null;
    ListNode current = head;
    ListNode next;

    while (current != null) {
      next = current.getNext(); // 1️⃣ Store next node
      current.setNext(prev); // 2️⃣ Reverse the link
      prev = current; // 3️⃣ Move prev to current
      current = next; // 4️⃣ Move current to next
    }

    return prev; // prev is now the new head
  }
}
