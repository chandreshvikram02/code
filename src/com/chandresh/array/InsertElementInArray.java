package com.chandresh.array;

import java.util.Scanner;

public class InsertElementInArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int n = sc.nextInt();

		int arr[] = new int[n];
		System.out.println("enter the elements of array");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("before reverse");

		for (int i = 0; i < n; i++) {
			System.out.println(arr[i]);
		}
		for (int i = 0; i < arr.length; i++) {
			int temp = arr[i];
			arr[i] = arr[arr.length - 1 - i];
			arr[arr.length - 1 - i] = temp;

		}

		System.out.println("after reverse");
		for (int i = 0; i < n; i++) {
			System.out.println(arr[i]);
		}
	}

}
