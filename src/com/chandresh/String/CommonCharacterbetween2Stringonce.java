package com.chandresh.String;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class CommonCharacterbetween2Stringonce {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter two input strings :");

		String firstString = sc.nextLine();

		String secondString = sc.nextLine();

		printCommonChars(firstString, secondString);

	}

	private static void printCommonChars(String str1, String str2) {

		char[] ch1 = str1.replaceAll(" ", "").toCharArray();
		char[] ch2 = str2.replaceAll(" ", "").toCharArray();
		
//		char[] ch1 = str1.toCharArray();
//		char[] ch2 = str2.toCharArray();

		Set<Character> set1 = new HashSet<>();
		Set<Character> set2 = new HashSet<>();

		for (Character c : ch1) {
			set1.add(c);
		}
		for (Character c : ch2) {
			set2.add(c);
		}

		set1.retainAll(set2);
		
		System.out.println(set1);
	}
    
	
}
