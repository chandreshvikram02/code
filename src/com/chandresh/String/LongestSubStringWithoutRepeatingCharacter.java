package com.chandresh.String;

import java.util.LinkedHashMap;
import java.util.Map;

public class LongestSubStringWithoutRepeatingCharacter {

	public static void main(String[] args) {

		LongestSubStringWithoutRepeatingCharacterinJava("abbac");
	}

	private static void LongestSubStringWithoutRepeatingCharacterinJava(String str) {

		String longestSubString = null;
		int longestSubStringLength = 0;

		Map<Character, Integer> map = new LinkedHashMap<>();

		//char[] charArray = str.toCharArray();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!map.containsKey(ch)) {
				map.put(ch, i);
			} else
			{
				i = map.get(ch);
				map.clear();
			}
		}

		if (map.size() > longestSubStringLength) {
			longestSubStringLength = map.size();
			longestSubString = map.keySet().toString();
		}

		System.out.println(longestSubString);
		System.out.println(longestSubStringLength);
	}
}
