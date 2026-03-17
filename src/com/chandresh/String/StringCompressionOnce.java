package com.chandresh.String;

public class StringCompressionOnce {

	public static void main(String[] args) {

		String str = "qwweeerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrc";
		System.out.println(compression2(str));
	}

	private static String compression2(String str) {

		String s = str.charAt(0) + "";

		int count = 1;

		for (int i = 1; i < str.length(); i++) {
			Character current = str.charAt(i);
			Character previous = str.charAt(i - 1);

			if (current == previous) {
				count++;
			} else {
				if (count >= 1) {
					s = s + count;
					count = 1;
				}
				s = s + current;
			}
		}
		if (count >= 1) {
			s = s + count;
			count = 1;
		}

		return s;

	}

}
