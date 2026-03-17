package com.chandresh.String;

public class RemoveAllVowel {

	public static void main(String[] args) {

		String str = "chandresh";
		char[] ch = str.toCharArray();

		String newString = "";

		String newInputString = str.replaceAll("[AEIOUaeiou]", "");
		System.out.println(newInputString);

		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u' || ch[i] == 'A'
					|| ch[i] == 'E' || ch[i] == 'I' || ch[i] == 'O' || ch[i] == 'U') {
				continue;
			} else {
				newString = newString + ch[i];
			}
		}

		System.out.println(newString);

	}

}
