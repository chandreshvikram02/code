package com.chandresh.String;

import java.util.HashMap;
import java.util.Scanner;

public class CharCountStringOnce {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String str = sc.nextLine();

		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				if (map.containsKey(ch)) {
					map.put(ch, map.get(ch) + 1);
				} else {
					map.put(ch, 1);
				}
			}
		}
		for (char ch : map.keySet()) {
			System.out.println(ch + "::" + map.get(ch));
		}
	}

}
