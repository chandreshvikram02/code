package com.chandresh.array;

import java.util.Arrays;

public class PushZeroToend {

	public static void main(String[] args) {

		int arr[] = { 12, 0, 7, 0, 8, 0, 3 };

		int n = arr.length;

		pushZeroToTheEnd(arr, n);

			System.out.println(Arrays.toString(arr));
	}

	private static void pushZeroToTheEnd(int[] arr, int n) {

	
		
		
		      int count = 0;
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] != 0) {
	                arr[count] = arr[i];
	                count++;
	            }
	        }
	        while (count < arr.length) {
	            arr[count] = 0;
	            count++;
	        }
		}
		
	}

