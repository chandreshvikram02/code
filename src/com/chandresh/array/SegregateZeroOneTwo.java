package com.chandresh.array;

public class SegregateZeroOneTwo {

	public static void main(String[] args) {

		int arr[] = { 0, 1, 2, 1, 0, 2, 0, 1, 2, 0, 0, 2, 2, 1, 1, 2 };

		DutchNationalFlag(arr);
		printArray(arr, arr.length);
	}

	private static void printArray(int[] arr, int length) {

		int i;
		for (i = 0; i < length; i++)
			System.out.print(arr[i] + " ");
		System.out.println("");

	}

	private static void DutchNationalFlag(int[] arr) {

		int zero = 0, one = 0, two = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0)
				zero++;
			else if (arr[i] == 1)
				one++;
			else
				two++;
		}

		for (int i = 0; i < zero; i++)
			arr[i] = 0;
		for (int i = zero; i < zero + one; i++)
			arr[i] = 1;
		for (int i = zero + one; i < arr.length; i++)
			arr[i] = 2;

	}

}
