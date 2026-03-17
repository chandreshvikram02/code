package com.chandresh.array;

import java.util.Scanner;

public class ArrayElementInsertion {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("entet array length");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("enter elements of array");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.println("arr["+ i + "] ------------>" + arr[i]);
		}

	}
}
