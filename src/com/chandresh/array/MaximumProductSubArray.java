package com.chandresh.array;

public class MaximumProductSubArray {

	public static void main(String[] args) {

		int arr[] = { -1, -3, 10, 0, 60 };

		int productValue = MaximumProductOfSubArray(arr);
		System.out.println("maximum value is ::" + productValue);

	}

	private static int MaximumProductOfSubArray(int[] arr) {

		if (arr.length == 0)
			return -1;

		
		int maxValue = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				int temp = 1;
				for (int k = i; k <= j; k++) {
					temp = temp * arr[k];
				}
				if (temp > maxValue) {
					maxValue = temp;
				}
			}
		}
		return maxValue;
	}

	
	}
