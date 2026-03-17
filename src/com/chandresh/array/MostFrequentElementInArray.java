package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;


public class MostFrequentElementInArray {

	public static void main(String[] args) {
		int arr[] = { 12, 11, 40, 12, 5, 6, 11, 12, 11 };
		// int arr[] = {1,2,3,4,5};
		int n = arr.length;
		MostFrequentElement(arr, n);
	}

	// function to find and print duplicates
	private static void MostFrequentElement(int[] arr, int n) {
		int frequency = 1;
		int element = 0;
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < n; i++) {
			if (map.containsKey(arr[i])) {

				map.put(arr[i], map.get(arr[i]) + 1);
			} else {
				map.put(arr[i], 1);
			}
		}

		for (Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() > frequency) {

				element = entry.getKey();
				frequency = entry.getValue();
			}

		}
		if (frequency > 1) {
			System.out.println("most frequent element is::" + element);
			System.out.println("most frequent frequency is::" + frequency);
		}
	}
}
