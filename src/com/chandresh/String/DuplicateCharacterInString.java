package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateCharacterInString {

	public static void main(String[] args) {

		duplicateCharacter("bread butter and bread");

	}

	private static void duplicateCharacter(String str) {

		HashMap<Character, Integer> map = new HashMap<>();

		char[] charArray = str.replaceAll(" ", "").toCharArray();
		System.out.println(charArray);

		for (Character c : charArray) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		
		
		Set<Map.Entry<Character, Integer>> entrySet = map.entrySet();

		for (Map.Entry<Character, Integer> entry : entrySet) {

			if (entry.getValue() > 1)

			{
				System.out.println(entry.getKey() + " === " + entry.getValue());
			}
		}

	}
}
