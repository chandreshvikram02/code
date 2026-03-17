package com.chandresh.array;

import java.util.Arrays;

public class ArrayTriplateSum {
	public static void main(String[] args) {

		getArrayTriplates(new int[] { 7, 5, 9, 3, 0, 8, 6 }, 12);
	}

	private static void getArrayTriplates(int[] arr, int sum) {

		System.out.println("input array is:: " + Arrays.toString(arr));
		Arrays.sort(arr);

		for (int i = 0; i < arr.length - 2; i++) {
			int left = i + 1;
			int right = arr.length - 1;

			while (left < right) {
				if (arr[i] + arr[left] + arr[right] == sum) {
					System.out.print(arr[i] + " ");
					System.out.print(arr[left] + " ");
					System.out.print(arr[right] + " ");
					System.out.println();
					left++;
					right--;
				} else if (arr[i] + arr[left] + arr[right] < sum) {
					left++;
				} else {
					right--;
				}
			}

		}
	}
}
