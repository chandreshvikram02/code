package com.chandresh.array;

public class BiggestAndSmallest {

	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44, 55, 66, 77, 88, 99 };
		
		int bigger=0;
		
		for(int i=0;i<arr.length;i++)
		{
			int big=arr[0];
			if(big<arr[i])
			{
				big=arr[i];
			}
			bigger=big;
		}
		System.out.println(bigger);
	}
}
