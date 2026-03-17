package com.chandresh.array;

import java.util.Arrays;

public class Merge2SortedArray {

	public static void main(String[] args) {

		int[] arr1 = { 1, 3, 5, 7 };
		int[] arr2 = { 2, 4, 6, 8, 10 };

		int[] merged = merge(arr1, arr2);
		System.out.println(Arrays.toString(merged));

	}

	private static int[] merge(int[] arr1, int[] arr2) {

		int m = arr1.length;
		int n = arr2.length;

		int merge[] = new int[m + n];

		int i = 0;
		int j = 0;
		int k = 0;

		while (i < m && j < n) {
			if (arr1[i] < arr2[j]) {
				merge[k] = arr1[i];
				i++;
				k++;
			} else {
				merge[k] = arr1[j];
				j++;
				k++;
			}

		}

		while (i < m) {
			merge[k] = arr1[i];
			i++;
			k++;
		}
		while (j < n) {
			merge[k] = arr2[j];
			j++;
			k++;
		}
		return merge;
	}

}
