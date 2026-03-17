package com.chandresh.String;

public class CountCharInString {

	public static void main(String[] args) {

		String str = "chandresh  vikram";
		char[] ch=str.toCharArray();
		int count = 0;
	
//		for(int i=0;i<str.length();i++)
//		{
//			if(str.charAt(i)!=' ')
//			{
//				count++;
//			}
//		}
//		
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]!=' ')
			{
				count++;
			}
		}
		System.out.println("total character count is "+ count);
	}
}
