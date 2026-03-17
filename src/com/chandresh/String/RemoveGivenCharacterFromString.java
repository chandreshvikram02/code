package com.chandresh.String;

public class RemoveGivenCharacterFromString {

	public static void main(String[] args) {

		String str = "spiders";

		char[] ch = str.toCharArray();

		char key = 'i';
		String result = "";

		for (int i = 0; i < ch.length; i++) {
			if (ch[i] != key) {
				result = result + ch[i];

			} else {
				continue;
			}

		}
		System.out.println(result);
	}
}
