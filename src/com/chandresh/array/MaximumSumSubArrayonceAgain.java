package com.chandresh.array;

public class MaximumSumSubArrayonceAgain {

	public static void main(String[] args) {

		int sum = getSubArraySum(new int[] { 2, -3, 7, -4, 2, 5, -8, 6, -1 });
		System.out.println(sum);

	}

	static int getSubArraySum(int[] arr) {
		int currentSum = 0;
		int maxSum = 0;

		for (int i = 0; i < arr.length; i++) {
			currentSum = currentSum + arr[i];

			if (currentSum > maxSum) {
				maxSum = currentSum;
			}

			if (currentSum < 0) {
				currentSum = 0;
			}
		}

		return maxSum;

	}
}
