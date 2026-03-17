package com.chandresh.array;

import java.util.Arrays;

public class SegrigateZeroOneAndTwo {

	public static void main(String[] args) {

		SegrigateZeroOneTwo(new int[] { 0,1,2,2,1,0,1,2 });
	}

	private static void SegrigateZeroOneTwo(int[] arr) {

		int zeroCount = 0;
		int OneCount = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				zeroCount++;
			}
			if (arr[i] == 1) {
				OneCount++;
			}
		}

		for (int i = 0; i < zeroCount; i++) {
			arr[i] = 0;
		}
		for (int i = zeroCount; i < (zeroCount + OneCount); i++) {
			arr[i] = 1;
		}

		for (int i = (zeroCount + OneCount); i < arr.length; i++) {
			arr[i] = 2;
		}
		System.out.println(Arrays.toString(arr));
	}
}
