package com.chandresh.String;

public class StringInitOfWords {

	public static void main(String[] args) {

		String str = "chandresh vikram software developer";

		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			if (i == 0 || (ch[i] != ' ' && ch[i - 1] == ' ')) {
				if (ch[i] >= 97 && ch[i] <= 122) {
					ch[i] = (char) (ch[i] - 32);
				} else if (ch[i] >= 65 && ch[i] <= 90) {
					ch[i] = (char) (ch[i] + 32);
				}
			}
		}
		str = new String(ch);
		System.out.println(str);
	}

}
