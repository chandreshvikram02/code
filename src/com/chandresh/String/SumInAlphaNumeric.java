package com.chandresh.String;

public class SumInAlphaNumeric {

	public static void main(String[] args) {

		String str = "123487659";
//		int sum = 0;
//		for (int i = 0; i < str.length(); i++) {
//			if (str.charAt(i) >= 48 && str.charAt(i) <= 57) {
//				sum = sum + str.charAt(i) - 48;
//			}
//		}
//
//		System.out.println(sum);
		
		
		
		

		char[] ch = str.toCharArray();
		int sum = 0;
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] >= 48 && ch[i] <= 57) {
				sum = sum + ch[i] - 48;
			}
		}

		System.out.println(sum);

	}

}
