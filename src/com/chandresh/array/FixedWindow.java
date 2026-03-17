package com.chandresh.array;

public class FixedWindow {

	public static void main(String[] args) {

		int[] arr = { 100,200,300,400 };
		int k = 2;

		int windowSum = 0;
		int low = 0;
		int high = k-1;
		int result = 0;

		for (int i = 0; i <= high; i++) {
			windowSum = windowSum + arr[i];
		}

		while (high < arr.length) {
			result = Math.max(windowSum, result);

			low++;
			high++;

			if (high == arr.length)
				break;
			windowSum = windowSum - arr[low - 1] + arr[high];
		}

		System.out.println("result is ::" + result);
	}
}