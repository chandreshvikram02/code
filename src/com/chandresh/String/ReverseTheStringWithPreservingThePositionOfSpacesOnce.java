package com.chandresh.String;

public class ReverseTheStringWithPreservingThePositionOfSpacesOnce {

	public static void main(String[] args) {
		String str = "I $%%Am Not^&*() String";
		char[] charArray = str.toCharArray();
		System.out.println("input string is::" + str);
		reverseString(charArray);
		String newStr=new String(charArray);
		System.out.println(newStr);
	}

	private static void reverseString(char[] ch) {

		int left = 0;
		int right = ch.length - 1;

		while (left < right) {
			if (!Character.isAlphabetic(ch[left])) {
				left++;
			} else if (!Character.isAlphabetic(ch[right])) {
				right--;
			} else {
				char temp = ch[left];
				ch[left] = ch[right];
				ch[right] = temp;
				left++;
				right--;
			}

		}

	}

}
