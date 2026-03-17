package com.chandresh.String;

import java.util.Scanner;

public class AllSubStringsOfStringProgram {

	private static void printAllSubstrings(String str) {
		System.out.println("All possible substrings of " + str + " are : ");

		for (int i = 0; i < str.length(); i++) {
			for (int j = i + 1; j <= str.length(); j++) {
				System.out.println(str.substring(i, j));
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Input String : ");

		String str = sc.next();

		printAllSubstrings(str);

	}
}