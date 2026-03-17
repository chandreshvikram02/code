package com.chandresh.array;

public class UnionAndIntersectionArray {

	public static void main(String[] args) {

		int arr1[] = { 1, 2, 4, 5, 6 };
		int arr2[] = { 2, 3, 5, 7 };
		int m = arr1.length;
		int n = arr2.length;
		printUnion(arr1, arr2, m, n);
		System.out.println("----------------");
		printIntersection(arr1, arr2, m, n);

	}

	private static void printIntersection(int[] arr1, int[] arr2, int m, int n) {
		int i = 0, j = 0;

		while (i < m && j < m) {
			if (arr1[i] < arr2[j]) {
				
				i++;
			} else if (arr1[i] > arr2[j]) {
				
				j++;
			} else {
				System.out.print(arr2[j] + " ");
				i++;
				j++;
			}
		}
      }
	

	private static void printUnion(int[] arr1, int[] arr2, int m, int n) {

		int i = 0, j = 0;

		while (i < m && j < n) {
			if (arr1[i] < arr2[j]) {
				System.out.print(arr1[i] + " ");
				i++;
			} else if (arr1[i] > arr2[j]) {
				System.out.print(arr2[j] + " ");
				j++;
			} else {
				System.out.print(arr2[j] + " ");
				i++;
				j++;
			}
		}
		while (i < m) {
			System.out.print(arr1[i++] + " ");
		}
		while (j < n) {
			System.out.print(arr2[j++] + " ");
		}
	}
}