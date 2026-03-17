package com.chandresh.array;

import java.util.Scanner;

public class InsertElementAtSpecifiedPosition {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int length = sc.nextInt();

		int arr[] = new int[length];
		System.out.println("enter the elements of array");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("before inserting new element");
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		System.out.println("enter position  u want to insert element");
		int position = sc.nextInt();
		System.out.println("enter the element  u want to insert ar specified position");
		int element = sc.nextInt();

		 arr = insert(arr, position, element);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	private static int[] insert(int[] arr, int index, int element) {

		if (arr.length < index) {
			System.out.println("invalid index");
			return arr;
		} else {
			int newArray[] = new int[arr.length + 1];
			System.out.println("new array length is ::" + newArray.length);

			for (int i = 0; i < index; i++) {
				newArray[i] = arr[i];
			}
			newArray[index] = element;

			for (int i = index; i < arr.length; i++) {
				newArray[i + 1] = arr[i];
			}
		//	System.out.println(" Second new array length is ::" + newArray.length);
			return newArray;
		}
	}

}
