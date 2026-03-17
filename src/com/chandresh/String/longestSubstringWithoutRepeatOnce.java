package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;

public class longestSubstringWithoutRepeatOnce {
	
	
	    public static void main(String[] args) {
	        String input = "abcabcbb";
	        int length = lengthOfLongestSubstring(input);
	        System.out.println("Length = " + length);
	    }

	    public static int lengthOfLongestSubstring(String s) {
	        Map<Character, Integer> map = new HashMap<>();  // stores char -> index
	        int maxLength = 0;
	        int start = 0;  // left side of window

	        for (int end = 0; end < s.length(); end++) {
	            char ch = s.charAt(end);

	            // If the character is already in the map and inside the current window
	            if (map.containsKey(ch) && map.get(ch) >= start) {
	                start = map.get(ch) + 1;  // Move the start of the window
	            }

	            map.put(ch, end);  // update character index
	            maxLength = Math.max(maxLength, end - start + 1);
	        }

	        return maxLength;
	    }
	


}
