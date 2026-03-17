package com.chandresh.array;

public class PalindromeInArray {

	public static void main(String[] args) {

		int arr[] = { 232, 12, 78, 898, 34543, 45 };

		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == revDig(arr[i])) {
				System.out.println("palindrome number in given array is ::" + arr[i] + " ");
				count++;
			}

		}

		System.out.println("total no. of palindrone in given array is ::" + count);
	}

	private static int revDig(int number) {

		int reverse = 0;
		while (number != 0) {
			int reminder = number % 10;
			reverse = reverse * 10 + reminder;
			number = number / 10;

		}
		return reverse;
	}

}
