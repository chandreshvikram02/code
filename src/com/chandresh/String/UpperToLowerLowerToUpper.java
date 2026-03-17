package com.chandresh.String;

public class UpperToLowerLowerToUpper {

	public static void main(String[] args) {

		String str = "Chandresh vikram IS a SUPERB eNGINEER";
		char ch[] = str.toCharArray();

//		for (int i = 0; i < str.length(); i++) {
//			if (str.charAt(i) >= 65 && str.charAt(i) <= 90) {
//				ch[i] = (char) (str.charAt(i) + 32);
//			} else if (str.charAt(i) >= 97 && str.charAt(i) <= 122) {
//				ch[i] = (char) (str.charAt(i) - 32);
//			}
//		}
//		System.out.println(new String(ch));
		
		
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] >= 65 && ch[i] <= 90) {
				ch[i] = (char) (ch[i] + 32);
			} else if (ch[i]  >= 97 && ch[i]  <= 122) {
				ch[i] = (char) (ch[i]  - 32);
			}
		}
		System.out.println(new String(ch));
	}

}
