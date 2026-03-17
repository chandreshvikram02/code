package com.chandresh.array;

public class SubArraySum {

	public static void main(String[] args) {

	//	findSubArray(new int[] { 12, 5, 31, 9, 21, 8, 40, 5 }, 12);
		
		findSubArray(new int[]{2, 4, 2, 8, 3, 3, 2, -4, 12}, 8);
		
	//	findSubArray(new int[]{42, 15, 12, 8, 6, 32}, 26);

	}

	static void findSubArray(int[] arr, int sum) {
		

		int currentSum = 0;
		
		
		for (int i = 0; i < arr.length; i++) {
			currentSum = arr[i];
			
//			if (currentSum == sum) {
//				System.out.println("Sum found at indexe " + i);
//				return;
//			}
			for (int j = i + 1; j < arr.length; j++) {
				currentSum = currentSum + arr[j];
				if (currentSum == sum) {
					for (int k = i; k <= j; k++) {
						System.out.print(arr[k] + " ");
							//	System.out.println("Sum found between indexes " + i + " and " + j);
					}
					System.out.println(" ");
				} else if (currentSum > sum)
					break;

			}
		}
	}
}
