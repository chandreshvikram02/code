package com.chandresh.array;

import java.util.HashMap;

public class AllcontiguousSubArraysWithGivenSum {

	public static void main(String[] args) {
		SubArraySum(new int[] { 2, 4, 2, 8, 3, 3, 2, -4, 12}, 8);

	}

	private static void SubArraySum(int[] arr, int sum) {

		int currentSum = 0;
		int start = 0;
		int end = -1;
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < arr.length; i++) {
			currentSum = currentSum + arr[i];
			if (currentSum - sum == 0) {
				start = 0;
				end = i;
				break;
			}
			if (map.containsKey(currentSum - sum)) {
				start = map.get(currentSum - sum) + 1;
				end = i;
				break;

			}
			map.put(currentSum, i);
		}
		if (end == -1)

		{
			System.out.println("not found");
		} else {
			System.out.println(start + "------" + end);
		}

		for (int i = start; i <= end; i++) {
			System.out.print(arr[i] + " ");
		}

	}
}
