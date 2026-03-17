package com.chandresh.array;

import java.util.Arrays;

public class RearrangePosAndNeg {

	public static void main(String[] args) {

		int arr[] = { -1, 2, -3, 4, 5, 6, -7, 8, 9, -6, 3 };

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			if (arr[left] < 0) {
				left++;
			}
			if (arr[right] > 0) {
				right--;
			}
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
		}

		System.out.println(Arrays.toString(arr));
	}

}
