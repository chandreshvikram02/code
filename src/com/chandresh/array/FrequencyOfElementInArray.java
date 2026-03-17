package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FrequencyOfElementInArray {

	public static void main(String[] args) {
		int arr[] = { 12, 11, 40, 12, 5, 6, 5, 12, 11 };
		// int arr[] = {1,2,3,4,5};
		int n = arr.length;
		findFrequency(arr, n);
	}

	// function to find and print duplicates
	private static void findFrequency(int[] arr, int n) {
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < n; i++) {
			if (map.containsKey(arr[i])) {

				map.put(arr[i], map.get(arr[i]) + 1);
			} else {
				map.put(arr[i], 1);
			}
		}
         System.out.print(map);
		
		for (Entry<Integer, Integer> entry : map.entrySet()) {

			System.out.println(entry.getKey() + ">>>>>>>>" + entry.getValue());

		}
	}

}
