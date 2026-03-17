package com.chandresh.array;

import java.util.Arrays;

public class Separate0sAnd1s {
    public static void main(String[] args) {
        int[] arr = {0, 1, 1, 0, 1, 0, 0, 1};

        int left = 0, right = arr.length - 1;

        while (left < right) {
            // Move left index if 0 is found
            if (arr[left] == 0 ) left++;
            // Move right index if 1 is found
            else if (arr[right] == 1) right--;

            // Swap if left is 1 and right is 0
            else {
            	int k=arr[left];
            	arr[left]=arr[right];
            	arr[right]=k;
            }
        }

        System.out.println("Separated array: " +Arrays.toString(arr));
    }
}
