package com.chandresh.String;

public class ReverseWordsOfSentence {

	public static void main(String[] args) {

		String str = "welcome to the world";
		System.out.println(str.length());
		String[] words = str.split(" ");
		System.out.println("word length is:: " + words.length);
		String result = "";

		for (int i = words.length - 1; i >= 0; i--) {
//			if (i == 0) {
//				result = result + words[i];
//			} else {
//				result = result + words[i] + " ";
//			}

			// System.out.println(result);
			System.out.print(words[i] + " ");
		}
	}
}
