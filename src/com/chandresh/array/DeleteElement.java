package com.chandresh.array;

import java.util.Scanner;

public class DeleteElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int length = sc.nextInt();

		int arr[] = new int[length];
		System.out.println("enter the elements of array");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("before deleting the element");
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		System.out.println("enter index  u want to delete element");
		int index = sc.nextInt();
		

		int  newArr[] = delete(arr, index);
		for (int i = 0; i < newArr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	private static int[] delete(int[] arr, int index) {

		if (arr.length < index) {
			System.out.println("invalid index");
			return arr;
		} else {
			int newArray[] = new int[arr.length - 1];
			System.out.println("new array length is ::" + newArray.length);

			for (int i = 0; i < index; i++) {
				newArray[i] = arr[i];
			}
			

			for (int i = index; i < arr.length; i++) {
				newArray[i - 1] = arr[i];
			}
			System.out.println(" Second new array length is ::" + newArray.length);
			return newArray;
		}
	}
}
