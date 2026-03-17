package com.chandresh.array;

public class LinearSearch {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };

		int search = 3;
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i] == search) {
				System.out.println("item found at index ::" + i);
				temp=temp+1;
				break;
			}
		}
		if (temp == 0) {
			System.out.println("element not available in array");
		}

	}

}
