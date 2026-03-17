package com.chandresh.array;

public class MergeTwoArray {
	
	public static void main(String[] args) {
		
		
		int arr1[] = { 10,20,30};
		int arr2[]= {40,50,60,70,80};
		
		int c[]= new int[arr1.length + arr2.length];
		
		for(int i=0;i<arr1.length;i++)
		{
			c[i]=arr1[i];
		}
		
		for(int i=0;i<arr2.length;i++)
		{
			c[arr1.length+i]=arr2[i];
		}
		
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
		}
	}

}
