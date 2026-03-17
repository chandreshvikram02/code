package com.chandresh.String;

import java.util.Scanner;

public class RemoveSpace {

	public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     String s = sc.nextLine();
	     char[] ch = s.toCharArray();
	     String s1 = "";
//	     for(int i=0;i<ch.length;i++){
//	         if(s.charAt(i)==' ')
//	         {
//	                 continue;
//	         }else{
//	             s1 = s1 + s.charAt(i);
//	         }
//	     }
	     for(int i=0;i<ch.length;i++){
	         if(s.charAt(i)!=' ')
	         {
	        	 s1 = s1 + s.charAt(i);;
	         }else{
	            continue;
	         }
	     }
	     System.out.println(s1);
	    }
}
