package com.chandresh.array;

public class BinarySearch {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };
		int search = 3;
		int li = 0;
		int hi = arr.length - 1;
		int mid = (li + hi) / 2;

		while (li<=hi) {
			if (arr[mid] == search) {
				System.out.println("element found at index::" + mid);
				break;
			} else if (arr[mid] < search) {
				li = mid + 1;
			} else {
				hi = mid - 1;
			}
			mid = (li + hi) / 2;
		}
		if (li > hi) {
			System.out.println("element not available");
		}

	}

}
