package com.chandresh.String;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class FirstRepeatedNonRepeatedCharInString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the string :");

		String input = sc.nextLine();

		firstRepeatedNonRepeatedChar(input);
	}

	private static void firstRepeatedNonRepeatedChar(String str) {

		HashMap<Character, Integer> map = new HashMap<>();

		char[] charArray = str.toCharArray();
		System.out.println(charArray);

		for (Character c : charArray) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
		// checking for first non-repeated character

		 Set<Map.Entry<Character, Integer>> entrySet = map.entrySet();

		for (Map.Entry<Character, Integer> entry : entrySet) {

			if (entry.getValue() == 1)

			{
				System.out.println("First Non-Repeated Character is ::" + entry.getKey());
				break;
			}
		}

		// checking for first repeated character

		Set<Map.Entry<Character, Integer>> entrySet1 = map.entrySet();

		for (Map.Entry<Character, Integer> entry : entrySet1) {

			if (entry.getValue() > 1)

			{
				System.out.println("First Repeated Character is ::" + entry.getKey());
				break;
			}
		}

	}
}
