package com.chandresh.array;

public class MaximumSumSubArray {

	public static void main(String[] args) {

	//	int arr[] = { -1, -3, 10, 0, 60, 11, 22};
		int arr[] = { 2, -3, 7, -4, 2,5,-8,6,-1};

		int productValue = MaximumSumOfSubArray(arr);
		System.out.println("maximum value is ::" + productValue);

	}

	private static int MaximumSumOfSubArray(int[] arr) {

		if (arr.length == 0)
			return -1;

		
		int maxValue = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				int temp = 0;
				for (int k = i; k <= j; k++) {
					temp = temp + arr[k];
				}
				if (temp > maxValue) {
					maxValue = temp;
				}
			}
		}
		return maxValue;
	}

}
