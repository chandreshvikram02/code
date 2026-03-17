package com.chandresh.array;

public class SubArrayOfAnArray {

	public static void main(String[] args) {
		int arr[] = { 5, 3, -1, 8 };

		subArray(arr);
	}

	private static void subArray(int[] arr) {

		int n = arr.length;

		for (int s = 0; s < n; s++) {
			for (int e = s; e < n; e++) {
				for (int i = s; i <= e; i++) {
					System.out.print(arr[i] + " ");
				}
				System.out.println();
			}
		}

	}

}
