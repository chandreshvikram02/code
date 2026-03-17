package com.chandresh.array;

public class PickElement {

	// A Java program to find a peak element

	// Find the peak element in the array
	static int findPeak(int arr[], int n) {
		// First or last element is peak element
		if (n == 1)
			return 0;
		if (arr[0] >= arr[1])
			return 0;
		if (arr[n - 1] >= arr[n - 2])
			return n - 1;
		// Check for every other element
		for (int i = 1; i < n - 1; i++) {
			// Check if the neighbors are smaller
			if (arr[i] >= arr[i - 1] && arr[i] >= arr[i + 1])
				return i;
		}
		return 0;
//		for(int i=0;i<n;i++)
//		{
//		if((i==0) || (arr[i-1]<arr[i]) && (i==n-1) || (arr[i]>arr[i+1]))
//		{
//			return i;
//		}
//		
//		}
//		
//		return 0;
	}

	// Driver Code
	public static void main(String[] args) {
		int arr[] = { 1, 3, 20, 4 };
	//	int arr1[]= {1, 10, 2, 3, 4, 5, 6};
		int n = arr.length;
		System.out.print("Index of a peak point is " + findPeak(arr, n));
		//System.out.println("element is ::" + arr[i]);
	}

	

}
