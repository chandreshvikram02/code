package com.chandresh.array;

public class firstAndSecondBiggest {

	public static void main(String[] args) {

		int arr[] = { 12, 11, 40, 12, 5, 6, 5, 12, 11 };

		int n = arr.length;

		firstAndSecondBiggestElement(arr, n);

	}

	private static void firstAndSecondBiggestElement(int[] arr, int n) {

		int firstBig = arr[0];
		int secBig = arr[1];
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > firstBig) {
				secBig = firstBig;

				firstBig = arr[i];
			}

		}

		System.out.println(firstBig);
		System.out.println(secBig);
	}

}
