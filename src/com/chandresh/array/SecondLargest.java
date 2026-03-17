package com.chandresh.array;

public class SecondLargest {

	public static void main(String[] args) {

		int arr[] = { 1, 1, 2, 3, 4, 4, 5, 5, 6 };
 
		int k=4;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			if (k== i-1) {
				
				System.out.println(arr[i]);
				break;
			}
		}
           
	}

}
