package algorithmtoolkit;

import java.util.Arrays;
import java.util.LinkedList;

public class TestRunner {
    public static void main(String[] args) {

        // ---------------- Sorting Tests ----------------
        int[] arr1 = {5, 1, 4, 2};
        SortingUtil.bubbleSort(arr1);
        System.out.println("Bubble Sort: " + Arrays.toString(arr1));

        int[] arr2 = {9, 3, 7, 1};
        SortingUtil.quickSort(arr2);
        System.out.println("Quick Sort: " + Arrays.toString(arr2));

        // ---------------- Search Tests ----------------
        int[] nums = {1, 3, 5, 7, 9};
        System.out.println("Linear Search (5): " + SearchUtil.linearSearch(nums, 5));
        System.out.println("Binary Search (7): " + SearchUtil.binarySearch(nums, 7));

        // ---------------- Stack Tests ----------------
        LinkedList<Integer> stack = new LinkedList<>();
        CollectionUtil.push(stack, 10);
        CollectionUtil.push(stack, 20);
        System.out.println("Stack Pop: " + CollectionUtil.pop(stack));

        // ---------------- Queue Tests ----------------
        LinkedList<String> queue = new LinkedList<>();
        CollectionUtil.enqueue(queue, "A");
        CollectionUtil.enqueue(queue, "B");
        System.out.println("Queue Dequeue: " + CollectionUtil.dequeue(queue));

        // ---------------- Performance Test ----------------
        long time = AnalysisUtil.timeAlgorithm(() -> {
            int[] arr = new int[50000];
            for (int i = 0; i < arr.length; i++) arr[i] = (int)(Math.random() * 10000);
            SortingUtil.mergeSort(arr);
        });

        System.out.println("Merge Sort (50k items): " + time + " ms");
    }
}
