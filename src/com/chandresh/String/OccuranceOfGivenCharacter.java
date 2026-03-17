package com.chandresh.String;

public class OccuranceOfGivenCharacter {

	public static void main(String[] args) {

		String str = "chandresh";
		char[] ch=str.toCharArray();
		//char ch='h';
		char ch1 = 'h';
	//	System.out.println(count(str, ch));
		System.out.println(count(ch, ch1));

	}

	private static int count(char[] ch, char ch1) {
		int res=0;
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==ch1)
			{
				res++;
			}
		}
		return res;
	}

	

//	private static int count(String str, char ch) {
//
//		int res = 0;
//
//		for (int i = 0; i < str.length(); i++) {
//			
//			if (str.charAt(i) == ch)
//				res++;
//		}
//		return res;
//	}

}
