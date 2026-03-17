package com.chandresh.array;

public class Insertionsort {

	public static void main(String[] args) {

		int arr[] = { 78, 100, 44, 55, 66, 01 };

		for (int i = 1; i < arr.length; i++) {
			int key = arr[i];
			int j = i - 1;

			while (j >= 0 && arr[j] > key) {
			//	arr[j + 1] = arr[j];
				 arr[j]=arr[j+1];
				j--;
			}
			arr[j + 1] = key;
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
