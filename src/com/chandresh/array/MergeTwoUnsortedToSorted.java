package com.chandresh.array;

import java.util.Arrays;

public class MergeTwoUnsortedToSorted {

	public static void main(String[] args) {

		int[] arr1 = { 1, 2, 3, 6, 5, 3 };
		int[] arr2 = { 4, 5, 3, 8, 7, 5 };
		int[] c = new int[arr1.length + arr2.length];

		for (int i = 0; i < arr1.length; i++) {
			c[i] = arr1[i];
		}
	//	System.out.println(Arrays.toString(resultantArray));

		for (int i = 0; i < arr2.length; i++) {
			c[arr1.length + i] = arr2[i];
		}
	//	System.out.println(Arrays.toString(resultantArray));

		for (int i = 0; i < c.length; i++) {
			for (int j = i+1; j < c.length; j++) {

				if (c[i] < c[j]) {
					int temp = c[i];
					c[i] = c[j];
					c[j] = temp;

				}
			}
		}

		System.out.println(Arrays.toString(c));
	}

}
