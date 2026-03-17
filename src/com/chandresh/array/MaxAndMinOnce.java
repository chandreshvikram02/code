package com.chandresh.array;

public class MaxAndMinOnce {

	public static void main(String[] args) {
		int arr[] = { 6, 2, 3, 4, 1, 9 };
		findMinAndMax(arr);
	}

	private static void findMinAndMax(int[] arr) {

		if (arr == null || arr.length == 0) {
			return;
		}

		int min = arr[0];
		int max = arr[0];

		for (int i = 1; i < arr.length; i++) {
			
//			min=Math.min(min, arr[i]);
//			max=Math.max(max, arr[i]);
			
			if (arr[i] > arr[0]) {
				max = arr[i];
			}
			if (arr[i] < arr[0]) {
				min = arr[i];
			}

		}
		System.out.println("max value is::" + max);
		System.out.println("min value is::" + min);

	}

}
