package com.chandresh.String;

public class ReverseWordInSentenceAtSamePosition {

	public static void main(String[] args) {

		String str = "hello myself king of this world";

		String[] words = str.split(" ");

		String reverseString = "";
		for (String w : words) {
			String revword = "";
			for (int i = w.length()-1; i >= 0; i--) {
				revword = revword + w.charAt(i);
			}

			reverseString = reverseString + revword + " ";
		}

		System.out.println(reverseString);
	}

}
