package com.chandresh.array;

import java.util.Arrays;

public class LongestConsecutiveSubSequence {
	

		public static void main(String args[])
		{
		int arr[] = {0,1,1,5,1,1,2,3,4,5,6,7,8,9};
		int N = arr.length;
		
		if(N == 1){
			System.out.println("Longest Consecutive subsequence: 1");
			return;
		}
		
	//		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int count = 1;
			int max_count = -1;
			for(int i=0; i < arr.length-1; i++)
			{
				if(arr[i+1] - arr[i] == 1)
				{
					count++;
				}
				else if(arr[i+1] - arr[i] == 0)
				{
					continue;
				}
				else
			{
				count = 1;
			}
				max_count = Math.max(max_count, count);
			}
		System.out.println("Longest Consecutive subsequence: "+max_count);
		System.out.println(count);
		}
	}



