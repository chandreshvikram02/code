package com.chandresh.String;

public class reverseString {

	public static void main(String[] args) {

		String str = "malayalam";
		System.out.println(str.length());
        char [] ch= str.toCharArray();
		String reverse = "";
		for (int i = str.length() - 1; i >= 0; i--) {
	//		for (int i =ch.length-1; i >= 0; i--) {
			reverse = reverse + str.charAt(i);
		}
		// System.out.println(reverse);
		if (reverse.equalsIgnoreCase(str)) {
			System.out.println("palindrome");
		} else {
			System.out.println("not palindrome");
		}
	}

}
