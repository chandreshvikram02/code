package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeat {

	public static void main(String[] args) {

		String input = "abcabcbb";

		int length = lengthOfLongestSubstring(input);
		System.out.println("Length = " + length);

	}

	private static int lengthOfLongestSubstring(String input) {
		int windowStart = 0;
		int windowEnd = 0;
		int n = input.length();

		Map<Character, Integer> map = new HashMap<>();

		int maxLength = Integer.MIN_VALUE;

		while (windowEnd < n) {
			char ch = input.charAt(windowEnd);

			if (map.containsKey(ch) && map.get(ch) >= windowStart) {
				windowStart = map.get(ch) + 1;
			}

			map.put(ch, windowEnd); // update character index
			maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
			windowEnd++;
		}

		return maxLength;
	}

}
