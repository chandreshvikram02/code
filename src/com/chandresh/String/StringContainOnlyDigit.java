package com.chandresh.String;

public class StringContainOnlyDigit {

	public static void main(String[] args) {
		String str = "123127123456asdfghj";

		 char[] ch=str.toCharArray();

	//	int size = str.length();


//		for(int i=0;i<str.length();i++)
//		{
//			if(str.charAt(i)>='0' && str.charAt(i)<='9')
//			{
//				i++;
//			}
//			else
//			{
//				System.out.println("not only digit");
//				System.exit(0);
//			}
//		}
//		
//		System.out.println("only digit available");
//		
		
		
		//for(int i=0;i<ch.length;i++)
		 int i=0;
		while(i!=ch.length)
		{
			if(ch[i]>= 48 && ch[i] <= 57)
			{
				i++;
			}
			else
			{
				System.out.println("not only digit");
				System.exit(0);
			}
		}
		
		System.out.println("only digit available");
	}

}
