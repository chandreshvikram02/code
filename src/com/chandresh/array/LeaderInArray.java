package com.chandresh.array;

public class LeaderInArray {
	public static void main(String[] args) {

		int array[] = { 16, 17, 4, 3, 5, 6, 9, 1, 8, 2 };
		int size = array.length;
		System.out.println("Leaders in the array are: ");

		for (int i = 0; i < size; i++) {
			int j;
			for (j = i + 1; j < size; j++) {
				if (array[i] <= array[j])
					break;
			}
			if (j == size)
				System.out.print(array[i] + " ");
		}
	}

}
