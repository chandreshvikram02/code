package com.chandresh.array;

import java.util.HashSet;

public class UnionAndIntersection {

	public static void main(String[] args) {

		int arr1[] = { 7, 1, 5, 2, 3, 6 };
		int arr2[] = { 3, 8, 6, 20, 7 };
		printUnion(arr1, arr2);
		printIntersection(arr1, arr2);
	}

	private static void printIntersection(int[] arr1, int[] arr2) {
		HashSet<Integer> hs = new HashSet<Integer>();
		for (int i = 0; i < arr1.length; i++) {
			hs.add(arr1[i]);
		}
		for (int i = 0; i < arr2.length; i++) {
			if(hs.contains(arr2[i]))
			{
				System.out.println(arr2[i]);
			}
		}
	}

	private static void printUnion(int[] arr1, int[] arr2) {
		HashSet<Integer> hs = new HashSet<Integer>();
		for (int i = 0; i < arr1.length; i++) {
			hs.add(arr1[i]);
		}

		for (int i = 0; i < arr2.length; i++) {
			hs.add(arr2[i]);
		}
		System.out.println(hs);
	}
}
