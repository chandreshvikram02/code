package com.chandresh.array;

public class BubbleSort {
	public static void main(String[] args) {

		int arr[] = { 78,100,44,55,66,01 };

		// we need to place n-1 element at appropriate position and last element will be placed automatically so arr.lenght-1
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr.length-1-i; j++) { 
				
			//	1st element will sort at 1st iteration ,2nd element will sort at 2nd iteration so equivalent to i
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
