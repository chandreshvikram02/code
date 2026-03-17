package com.chandresh.String;

public class PanagramOnce {

	public static void main(String[] args) {
		
		String str="MY NAME IS CHANDRESH";
		  String sentence = "The quick brown fox jumps over the lazy dog";
		
		if(isPanagram(sentence))
		{
			System.out.println("string is panagram");
		}
		else{
			System.out.println("not a panagram");
		}

	}

	private static boolean isPanagram(String str) {
		
		String lowerCase=str.toLowerCase();
		
		for(char ch='a';ch<='z';ch++)
		{
				if(lowerCase.indexOf(ch)==-1)
				{
					return false;
				}
				
				
		}
		return true;
	}

}
