package com.chandresh.String;

public class DuplicateCharacterInStringOnce {

	public static void main(String[] args) {
		
		int count=0;
		String str="chandresh vikram";
		char [] ch=str.replace(" ", "").toCharArray();
		System.out.print(ch);
		
		for(int i=0;i<str.length();i++)
		{
			for(int j=i+1;j<str.length();j++)
			{
				//if(ch[i]==ch[j])
				if(str.charAt(i)==str.charAt(j))	
				{
					count ++;
					System.out.println(ch[i]);
					
				}
			}
		}
        System.out.println(count);
	}

}
