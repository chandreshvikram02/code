package com.chandresh.String;

import java.util.HashMap;

public class OccurrencesOfEachCharacterInString {

	public static void main(String[] args) {
		characterCount("Java J2EE Java JSP J2EE");

	}

	private static void characterCount(String str) {

		HashMap<Character, Integer> charCountMap = new HashMap<Character, Integer>();
		
		

		char[] charArray = str.replaceAll(" ","").toCharArray();

		for (char ch : charArray) {
			if (charCountMap.containsKey(ch)) {

				charCountMap.put(ch, charCountMap.get(ch) + 1);
			} else {

				charCountMap.put(ch, 1);
			}
		}

		System.out.println(str + " : " + charCountMap);

	}

}
