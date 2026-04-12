package com.logic.building.array;

import java.util.Arrays;

public class SortedArrayZeroMover {

  public static void main(String[] args) {
    int[] arr = {1, 3, 0, 4, 5, 0, 2, 0};

    System.out.println("Input: " + Arrays.toString(arr));

    moveZeroSortArrayMySolution(arr.clone());
    moveZeroSortArrayJatinSolution(arr.clone());
  }

  public static void moveZeroSortArrayMySolution(int[] arr) {
    int i = 0;
    int j = arr.length - 1;

    while (i < j) {
      if (arr[i] == 0 && arr[j] != 0) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
      } else if (arr[i] != 0) {
        i++;
      } else if (arr[j] == 0) {
        j--;
      }
    }

    System.out.println("- - - My Solution - - -");
    System.out.println("After Moving & Before Sorting: " + Arrays.toString(arr));

    sortArray(arr, j);

    System.out.println("Output: " + Arrays.toString(arr));
  }

  public static void sortArray(int[] arr, int end) {
    for (int i = 0; i < end - 1; i++) {
      for (int j = i + 1; j < end; j++) {
        if (arr[i] > arr[j]) {
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
        }
      }
    }
  }

  public static void moveZeroSortArrayJatinSolution (int[] arr) {
    int index = 0;

    for (int num : arr) {
      if (num != 0) {
        arr[index] = num;
        index++;
      }
    }

    System.out.println("- - - Jatin Solution - - -");
    System.out.println("Before Moving & Before Sorting: " + Arrays.toString(arr));

    for (int i = index; i < arr.length; i++) {
      arr[i] = 0;
    }

    System.out.println("After Moving & Before Sorting: " + Arrays.toString(arr));

    Arrays.sort(arr, 0, index);

    System.out.println("Output: " + Arrays.toString(arr));
  }
}
