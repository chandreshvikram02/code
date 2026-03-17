package com.chandresh.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class MostFrequentElementProgram {

	static void getMostFrequentElement(int inputArray[]) {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i : inputArray) {
			if (map.containsKey(i)) {

				map.put(i, map.get(i) + 1);
			} else {

				map.put(i, 1);
			}
		}

		System.out.println("Element Count : " + map);

		int element = 0;

		int frequency = 1;

		Set<Entry<Integer, Integer>> entrySet = map.entrySet();

		for (Entry<Integer, Integer> entry : entrySet) {
			if (entry.getValue() > frequency) {
				element = entry.getKey();

				frequency = entry.getValue();
			}
		}

		if (frequency > 1) {
			System.out.println("Input Array : " + Arrays.toString(inputArray));

			System.out.println("The most frequent element : " + element);

			System.out.println("========================");
		} else {
			System.out.println("Input Array : " + Arrays.toString(inputArray));

			System.out.println("No frequent element. All elements are unique.");

			System.out.println("=========================");
		}
	}

	public static void main(String[] args) {
		getMostFrequentElement(new int[] { 4, 5, 8, 7, 4, 7, 6, 7 });

		getMostFrequentElement(new int[] { 1, 2, 7, 5, 3, 6 });
	}
}
