package com.chandresh.String;

public class Swap2StringVariableWithoutThird {
	
	public static void main(String[] args) {
		
		String s1="chandresh";
		String s2="vikram";
		
		s1=s1+s2;
		s2=s1.substring(0, s1.length()-s2.length()); // s1.substring(0,15-6);
		s1=s1.substring(s2.length());               // s1.substring(9); 
		System.out.println("after swaping s1 is :: " + s1);
		System.out.println("after swaping s2 is :: " + s2);
	}

}
