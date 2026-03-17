package com.chandresh.array;

import java.util.Scanner;

public class SearchelementInArray {

	public static void main(String[] args) {
		
		int arr[]= {11,22,33,44,55,66,77,88,99};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the element u want to search");
		int element = sc.nextInt();
		
		int index=search(arr,element);
				if(index>=0)
				{
					System.out.println("element found at specified index ::"+ index);
				}
				else
				{
					System.out.println("element not available");
				}
	}

	private static int search(int[] arr, int element) {
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==element)
			{
				return i;
			}
		}
		
		return 0;
	}

}
