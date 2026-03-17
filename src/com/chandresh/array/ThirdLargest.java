package com.chandresh.array;

import java.util.Arrays;

public class ThirdLargest {

	static int thirdLar(final int[] arr) {

        final int[] array = Arrays.stream(arr).map(i -> -i).sorted().distinct().limit(3).toArray();

        return -array[Math.min(2, array.length - 1)];
    }

    public static void main(final String args[]) {

        System.out.println(thirdLar(new int[] { 3,2,9,10,22,22,9,103,4,2,1,2,3,0,5 }));

    }

}
