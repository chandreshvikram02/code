package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;

public class DistinctElementIn2Array {

	public static void main(String[] args) {

		int arr1[] = { 1, 2, 3, 4 };
		int arr2[] = { 3, 4, 5, 6 };

		Map<Integer, Integer> map = new HashMap<>();

		// Insert elements of arr1
		for (int i = 0; i < arr1.length; i++) {

			// map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);

			if (map.containsKey(arr1[i])) {
				map.put(arr1[i], map.get(arr1[i]) + 1);
			} else {
				map.put(arr1[i], 1);
			}
		}

		// Insert elements of arr2
		for (int i = 0; i < arr2.length; i++) {
			// map.put(arr2[i], map.getOrDefault(arr2[i], 0) + 1);
			if (map.containsKey(arr2[i])) {
				map.put(arr2[i], map.get(arr2[i]) + 1);
			} else {
				map.put(arr2[i], 1);
			}
		}

		System.out.println("Distinct elements:");

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() == 1) {
				System.out.print(entry.getKey() + " ");
			}
		}
	}
}