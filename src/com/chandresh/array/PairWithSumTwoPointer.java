package com.chandresh.array;

import java.util.Arrays;

public class PairWithSumTwoPointer {

    public static void main(String[] args) {
        int[] arr = {1, 5, 7, -1, 5};
        int target = 6;

        findPairsWithSum(arr, target);
    }

    public static void findPairsWithSum(int[] arr, int target) {
        Arrays.sort(arr); // Step 1: sort array
        int start = 0;
        int end = arr.length - 1;

        System.out.println("Pairs with sum " + target + ":");

        while (start < end) {
            int sum = arr[start] + arr[end];

            if (sum == target) {
                System.out.println("(" + arr[start] + ", " + arr[end] + ")");
                // Move both pointers to avoid duplicate pair
                start++;
                end--;
            } else if (sum < target) {
                start++;
            } else {
                end--;
            }
        }
    }
}
