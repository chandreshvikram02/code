package com.chandresh.array;

import java.util.Arrays;

public class SegregateZeroAndOne {

	public static void main(String[] args) {

		int[] arr = { 0, 1, 0, 1, 1, 1, 0, 0, 0, 0 };

		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				arr[count] = arr[i];
				count++;
			}
		}

		while (count < arr.length) {
			arr[count] = 1;
			count++;
		}
		
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.print(arr[i] + " ");
//		}
       
		System.out.println(Arrays.toString(arr));
	}
}