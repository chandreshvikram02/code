package com.chandresh.array;

public class MissingNumber {

	public static void main(String[] args) {
		int[] array = { 1, 2, 4, 5, 8, 9 };
		System.out.println("missing no. are ::-");

		for (int i = 0; i < array.length-1 ; i++) {
			for (int j = array[i] + 1; j < array[i + 1]; j++) {
				System.out.println(j);
			}
		}

	}

}
