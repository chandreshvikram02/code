package com.chandresh.array;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FirstNonRepeatedElement {

	public static void main(String[] args) {
		
			int arr[] = { 12, 11, 40, 12, 5, 6, 5, 12, 11 };
			int n = arr.length;
			firstNonRepeatElement(arr, n);
		}

		private static void firstNonRepeatElement(int[] arr, int n) {
			Map<Integer, Integer> map = new LinkedHashMap<>();

			for (int i = 0; i < n; i++) {
				if (map.containsKey(arr[i])) {

					map.put(arr[i], map.get(arr[i]) + 1);
				} else {
					map.put(arr[i], 1);
				}
			}

			System.out.println(map);

			Set<Map.Entry<Integer, Integer>> entryset = map.entrySet();
			
			
			for(Map.Entry<Integer, Integer> entry: entryset)
			{
				if(entry.getValue()==1)
				{
					System.out.print(entry.getKey() + " ");
					break;
				}
			}
			
			
			

	}

}
