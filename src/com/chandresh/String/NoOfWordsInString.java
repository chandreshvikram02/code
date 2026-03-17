package com.chandresh.String;

public class NoOfWordsInString {

	public static void main(String[] args) {

		String str = "my name is king";
		System.out.println("string length is ::" + str.length());
		char[] ch=str.toCharArray();

		int count = 1;
//		for (int i = 0; i < str.length(); i++) {
//
//			if (str.charAt(i) == ' ' && str.charAt(i + 1) != ' ') {
//				count++;
//			}
//		}
	
		
		String[ ] arr1=str.split(" ");
		System.out.println("line   "+arr1.length);
		
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==' ' && ch[i+1]!=' ')
			{
				count++; 
			}
		}
		System.out.println(count);
	}

}
