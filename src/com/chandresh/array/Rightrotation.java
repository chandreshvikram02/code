package com.chandresh.array;

public class Rightrotation {
	
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };
		int n = 3;

		System.out.println("original array");

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		for (int i = 0; i < n; i++) {

			int j;
			int last = arr[arr.length-1];
			for (j = arr.length-1; j >0; j--) {
				arr[j] = arr[j - 1];
			}
			arr[0] = last;
		}

		System.out.println("after rotation right  array");

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
