package com.chandresh.array;

public class PushZeroToStart {

	public static void main(String[] args) {

		int[] arr = { 1, 0, 3, 0, 4, 6};

		int n = arr.length;

		pushZeroToStart(arr, n);
		System.out.println("after pushing zero to the start");

		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	private static void pushZeroToStart(int[] arr, int n) {

		int count = arr.length-1;

		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[i] != 0) {
				arr[count--] = arr[i];
			}
		}

		while (count >= 0) {
			arr[count--] = 0;
		}    
		
	/*	 int count = arr.length - 1;
		    for (int i = arr.length - 1; i >= 0; i--) {
		        if (arr[i] != 0) {
		        	arr[count] = arr[i];
		        	count--;
		        }
		    }
		    while (count >= 0) {
		    	arr[count] = 0;
		    	count--;
		    }   */
	}
	
	
   

}
