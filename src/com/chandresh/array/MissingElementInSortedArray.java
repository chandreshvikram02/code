package com.chandresh.array;

public class MissingElementInSortedArray {
	
	public static void main(String[] args) {
		

		int arr[]= {1,2,3,4,5,7};
		 int sum=0;
		int expextedElements=arr.length+1;
		int totalSum= expextedElements*(expextedElements+1)/2;
		for(int i=0;i<arr.length;i++)
		{
			 sum=sum + arr[i];
		}
		
		System.out.println("missing element is::" + (totalSum-sum));
	}

}
