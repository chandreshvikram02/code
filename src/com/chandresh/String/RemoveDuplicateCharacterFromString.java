package com.chandresh.String;

import java.util.HashMap;

public class RemoveDuplicateCharacterFromString {

	public static void main(String[] args) {

		String s = "chandresh vikram";
		HashMap<Character, Integer> map = new HashMap<>();
		String ans = "";
		char[] ch = s.toCharArray();
		System.out.println(ch);
		for (int i = 0; i < ch.length; i++) {
			if (!map.containsKey(ch[i])) {
				map.put(ch[i], 1);
				ans = ans + ch[i];
			} 
//			else {
//				map.put(ch[i], 1);
//			}
		}
		System.out.print(ans);
	}
}
