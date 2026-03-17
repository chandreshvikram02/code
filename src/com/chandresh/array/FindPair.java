package com.chandresh.array;

import java.util.Arrays;

public class FindPair {
	public static void main(String[] args) {
		findThePairs(new int[] { 4, 6, 5, -10, 8, 5, 20 }, 10);

	}

	private static void findThePairs(int[] arr, int sum) {

		System.out.println("input array is:: " + Arrays.toString(arr));
		Arrays.sort(arr);
		
		int i=0;
		int j=arr.length-1;
	//	int count=0;
		while(i<j)
		{
			if(arr[i] + arr[j]==sum)
			{
				System.out.print(arr[i] + " ");
				System.out.print(arr[j] + " ");
				System.out.println();
		//		count++;
			
				i++;
				j--;
			}
			else if(arr[i] + arr[j]<sum)
			{
				i++;
			}
			else if(arr[i] + arr[j]>sum)
			{
				j--;
			}
			
		}
	//	System.out.println(count);
	}

}
