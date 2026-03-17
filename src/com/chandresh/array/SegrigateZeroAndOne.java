package com.chandresh.array;

public class SegrigateZeroAndOne {

	public static void main(String[] args) {

		sortBinaryArray(new int[] { 1, 0, 1, 1, 0, 1, 0, 0 });
	}

	private static void sortBinaryArray(int[] arr) {

		int zeroCount = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				zeroCount++;
			}
		}
		System.out.println("totalZero is ::" + zeroCount);

		for (int i = 0; i < zeroCount; i++) {
			arr[i] = 0;
		}
		for (int i = zeroCount; i < arr.length; i++) {
			arr[i] = 1;
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
