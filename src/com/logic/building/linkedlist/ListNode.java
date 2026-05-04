package com.logic.building.linkedlist;

/**
 * Represents a single node in a singly linked list.
 * Each node holds an integer value and a reference to the next node.
 */
public class ListNode {
  private int data;
  private ListNode next;

  public ListNode(int data) {
    this.data = data;
  }

  public int getData() {
    return data;
  }

  public ListNode getNext() {
    return next;
  }

  public void setNext(ListNode next) {
    this.next = next;
  }
}
