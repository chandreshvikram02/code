package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class RemoveDuplicateInArray {

	public static void main(String[] args) {
		int arr[] = { 5, 1, 2, 6, 4, 4, 5, 6, 8, 7 };
		removeDuplicateUsingHashing(arr);
	}

	private static void removeDuplicateUsingHashing(int[] arr) {

		Map<Integer, Integer> map = new HashMap<>();
		int len = arr.length;
		for (int i = 0; i < len - 1; i++) {

			if (map.containsKey(arr[i])) {

				map.put(arr[i], map.get(arr[i]) + 1);
			} else {

				map.put(arr[i], 1);
			}
		}
		System.out.println(map);
		Set<Map.Entry<Integer, Integer>> entrySet = map.entrySet();

		for (Map.Entry<Integer, Integer> entry : entrySet) {

			if (entry.getValue() == 1) {
                System.out.print(entry.getKey() + " ");
            }
		}
		
	}
}