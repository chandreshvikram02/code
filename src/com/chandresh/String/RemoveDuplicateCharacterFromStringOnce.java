package com.chandresh.String;

public class RemoveDuplicateCharacterFromStringOnce {

	public static void main(String[] args) {

		String str = "chandresh vikram";
		String newStr = "";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch != ' ') {
				if (newStr.indexOf(ch) == -1) {
					newStr = newStr + ch;
				}
			}
		}
		System.out.println(newStr);

	}
}
