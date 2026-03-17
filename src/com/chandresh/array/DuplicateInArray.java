package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateInArray {

	public static void main(String[] args) {
	//	int arr[] = { 12, 11, 40, 12, 5, 6, 5, 12, 11 };
		 int arr[] = {1,2,3,4,5,1,2,3};
		int n = arr.length;
		printDuplicates(arr, n);
	}

	private static void printDuplicates(int[] arr, int n) {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
                
		boolean duplicate = false;
		for (int i = 0; i < arr.length; i++) {
			 
			if (map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i]) + 1);
			} else {
				map.put(arr[i], 1);
			}
		}

		Set<Map.Entry<Integer, Integer>> entryset = map.entrySet();
		for (Map.Entry<Integer, Integer> entry : entryset) {
			if (entry.getValue() > 1) {
				System.out.print(entry.getKey() + " ");
				 duplicate=true;
			}
		}
		if(!duplicate)
		{
			System.out.println("no duplicate");
		}

	}
}