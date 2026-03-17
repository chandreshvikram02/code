package com.chandresh.String;

public class Panagram {

	public static void main(String[] args) {

		String str = "THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG ";
	//	String x="MY NAME IS CHANDRESH";
		str = str.toLowerCase();

		str = str.replace(" ", "");
		char[] ch = str.toCharArray();
		int length = ch.length;
		int[] arr = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		
		int i = 0;
		while (i != length) {
			int index = ch[i] - 97;  //a-z 97-122  A-Z 65-90
			arr[index] = 1;
			i++;
		}
		i = 0;
		while (i != 26) {
			if (arr[i] == 1) {
				i++;
			} else {
				System.out.println("not panagram");
				System.exit(0);
			}
		}
		System.out.println("panagram");
	}
}
