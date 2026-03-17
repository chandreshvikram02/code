package com.chandresh.String;

public class OneStringRotationOfAnother {

	public static void main(String[] args) {

		String s1 = "hello";
		String s2 = "vinay";

		if (s1.length() != s2.length()) {
			System.out.println("no rotation");
		} else {
			String s3 = s1 + s2;
			if (s3.contains(s1)) {
				System.out.println("yes");
			} else {
				System.out.println("no");
			}
		}
	}
}
