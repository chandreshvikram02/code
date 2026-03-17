package com.chandresh.String;

public class StringCompression {

	public static void main(String[] args) {

		String str = "qwweeerrrrc";
	//	System.out.println(compression1(str));
	//	System.out.println(compression22(str));
		System.out.println(compression2(str));
	}

//	private static String compression22(String str) {
//		String s = str.charAt(0) + "";
//		int count = 1;
//		for (int i = 1; i < str.length(); i++) {
//			char current = str.charAt(i);
//			char previous = str.charAt(i - 1);
//
//			if (current == previous) {
//				count++;
//			} else {
//				if (count > 1) {
//					s = s + count;   // 
//					count = 1;
//				}
//				s = s + current;
//			}
//		}
//		if (count > 1) {
//			s = s + count;
//			count = 1;
//		}
//
//		return s;
//	}

	private static String compression2(String str) {
		String s = str.charAt(0) + "";
		int count = 1;
		for (int i = 1; i < str.length(); i++) {
			char current = str.charAt(i);
			char previous = str.charAt(i - 1);

			if (current == previous)
			{
				count++;
			} 
			else 
			{
				if (count >= 1) {
					s = s + count;
					count = 1;
				}
				s = s + current;
			}
		}
		if (count >= 1) {
			s = s + count;
			//count = 1;
		}

		return s;
	}

//	private static String compression1(String str) {
//		String s = str.charAt(0) + "";
//
//		for (int i = 1; i < str.length(); i++) {
//			char current = str.charAt(i);
//			char previous = str.charAt(i - 1);
//
//			if (current != previous) {
//				s = s + current;
//			}
//		}
//		return s;
//	}

}
