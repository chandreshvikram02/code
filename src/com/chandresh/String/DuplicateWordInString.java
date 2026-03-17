package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DuplicateWordInString {

	public static void main(String[] args) {

		duplicateWord("bread butter and bread butter bread");

	}

	private static void duplicateWord(String strg) {
		
		HashMap<String, Integer> map = new HashMap<>();

		String[] words = strg.split(" ");
		
		for (String word : words) {
			if (map.containsKey(word)) {
				map.put(word, map.get(word) + 1);
			} else {
				map.put(word, 1);
			}
		}

		Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
         
//		int maxcount = 1;
//		String maxword = "";
		
		for (Map.Entry<String, Integer> entry : entrySet) {

			if (entry.getValue() > 1)

			{
//				maxcount = entry.getValue();
//				maxword = entry.getKey();
				System.out.println(entry.getKey() + " === " + entry.getValue());
			}
		}
//		if (maxcount > 1) {
//			System.out.println("most frequent element is::" + maxword);
//			System.out.println("most frequent frequency is::" + maxcount);
//		}
	}

}
