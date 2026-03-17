package com.chandresh.String;

public class CharacterCountInEachWord {

	public static void main(String[] args) {
	//	String str = "my name chandresh vikram";
		String str="rama and laxmana";
		char[] ch=str.toCharArray();
		
//		for (int i = 0; i < str.length(); i++) {
//			String newString = "";
//			while (i < str.length() && str.charAt(i) != ' ') {
//				newString = newString + str.charAt(i);
//				i++;
//			}
//			if (newString.length() > 0) {
//				System.out.println(newString + "------------->>>>>>>>>>>" + newString.length());
//			}
//		}
		for (int i = 0; i < ch.length; i++) {
			String newString = "";
			while (i < ch.length && ch[i] != ' ') {
				newString = newString + ch[i];
				i++;
			}
			if (newString.length() > 0) {
				System.out.println(newString + "------------->>>>>>>>>>>" + newString.length());
			}
		}
		
		String[] words=str.split(" ");
		for(String word : words)
		{
			System.out.println(word + " --->>  "+    word.length());
		}
		

	}

}
