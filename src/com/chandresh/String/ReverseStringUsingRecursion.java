package com.chandresh.String;

public class ReverseStringUsingRecursion {

	public static void main(String[] args) {

		String str = "chandresh";

		String reverse = reverse(str);
		System.out.println(reverse);
	}

	private static String reverse(String str) {

		if (str == null || str.length() <= 1) {
			return str;
		}

		return reverse(str.substring(1)) + str.charAt(0);
	}
}
