package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MaxicumOccuranceCharacterInString {

	public static void main(String[] args) {

		printMaxOccurringChar("Java Concept Of The Day");
	}

	private static void printMaxOccurringChar(String str) {

		HashMap<Character, Integer> map = new HashMap<>();

	
		char[] charArray = str.replaceAll(" ", "").toCharArray();
		System.out.println(charArray);
		for (char c : charArray) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}

		Set<Map.Entry<Character, Integer>> entrySet = map.entrySet();

		int maxcount = 0;
		char maxchar = 0;
		for (Map.Entry<Character, Integer> entry : entrySet) {

			if (entry.getValue() > maxcount)

			{
				maxcount = entry.getValue();
				maxchar = entry.getKey();
			}
		}
		System.out.println(maxchar + "----------->" + maxcount);
	}

}
