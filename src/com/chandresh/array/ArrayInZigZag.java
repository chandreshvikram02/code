package com.chandresh.array;

public class ArrayInZigZag {

	public static void main(String[] args) {

		int arr1[] = { 10, 20, 30 };
		int arr2[] = { 40, 50, 60, 70, 80 };

		int res[] = new int[arr1.length + arr2.length];

		int i = 0, j = 0;

		for (int k = 0; k < res.length;) {
			if (i < arr1.length) {
				res[k] = arr1[i];
				i++;
				k++;
			}
			if (j < arr2.length) {
				res[k] = arr2[j];
				j++;
				k++;
			}
		}
		System.out.println("zigzag");
		for (int l = 0; l < res.length; l++) {
			System.out.print(res[l] + " ");
		}
	}
}
