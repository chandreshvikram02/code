package com.chandresh.array;

public class FixedNotVariableWindow {
	public static void main(String[] args) {

		int[] arr = { 2, 3, 1, 2, 4, 3 };
		int target = 7;

		int low = 0;
		int high=0;
		int sum = 0;
		int minLength = Integer.MAX_VALUE;

	//	for (int right = 0; right < arr.length; right++) {
		
		while(high<arr.length) {

			sum += arr[high];

			while (sum >= target) {

				// int length=high-low+1;
				minLength = Math.min(minLength, high - low + 1);

				sum -= arr[low];
				low++;
			}
			high ++;
		}

		if (minLength == Integer.MAX_VALUE)
			System.out.println(0);
		else
			System.out.println(minLength);
	}
}
