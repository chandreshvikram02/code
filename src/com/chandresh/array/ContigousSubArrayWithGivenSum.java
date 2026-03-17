package com.chandresh.array;

import java.util.Arrays;
import java.util.HashMap;

public class ContigousSubArrayWithGivenSum {

	private static void hashingMethod(int[] arr, int givenSum) {
		System.out.println("Given Array : " + Arrays.toString(arr));

		System.out.println("Given Sum : " + givenSum);

		System.out.println("Contiguous Sub Arrays With Sum " + givenSum + " Are : ");

		int currentSum = 0;

		HashMap<Integer, Integer> map = new HashMap<>();

		map.put(0, -1);

		for (int i = 0; i < arr.length; i++) {

			currentSum = currentSum + arr[i];

			if (map.containsKey(currentSum - givenSum)) {

				printSubArray(arr, map.get(currentSum - givenSum) + 1, i);
			}

			map.put(currentSum, i);
		}
	}

	// Utility Method To Print Sub Array

	private static void printSubArray(int[] inputArray, int start, int end) {
		System.out.print("[");

		for (int i = start; i <= end; i++) {
			System.out.print(" " + inputArray[i]);
		}

		System.out.println(" ]");
	}

	public static void main(String[] args) {
		hashingMethod(new int[] { 2, 4, 2, 8, 3, 3, 2, -4, 12 }, 8);

		System.out.println("=====================================");

		hashingMethod(new int[] { 5, -9, 4, -2, 7, 1, -4, -3, -7 }, -7);

		System.out.println("=====================================");

		hashingMethod(new int[] { 7, 3, 6, 5, 21, -6, -15, 28, 8 }, 21);
	}
}
