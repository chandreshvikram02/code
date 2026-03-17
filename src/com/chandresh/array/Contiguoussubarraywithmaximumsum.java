package com.chandresh.array;

public class Contiguoussubarraywithmaximumsum {

	public static void main(String[] args) {
		int maximumSum = getSubArrayWithMaxSum(new int[] { 2, -3, 7, -4, 2, 5, -8, 6, -1 });
		System.out.println(maximumSum);
	}

	private static int getSubArrayWithMaxSum(int[] arr) {

		int currentSum = 0;
		int maximumSum = 0;

		for (int i = 0; i < arr.length; i++) {
			currentSum = currentSum + arr[i];
			if (currentSum > maximumSum) {
				maximumSum = currentSum;
			}
			if (currentSum < 0) {
				currentSum = 0;
			}
		}
		return maximumSum;
	}
}
