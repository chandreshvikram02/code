package com.chandresh.array;

import java.util.Arrays;

public class MinAbsoluteDiffbetween2elementofarray {

	public static void main(String[] args) {
		 int[] arr = {5, 2, 9, 1};

	        Arrays.sort(arr);
	        int minDiff = Integer.MAX_VALUE;

	        for (int i = 1; i < arr.length; i++) {
	            int diff = Math.abs(arr[i] - arr[i - 1]);
	            
	            if(diff<minDiff)
	            {
	            	minDiff=diff;
	            }
	        }

	        System.out.println("Minimum absolute difference: " + minDiff);

	}

}
