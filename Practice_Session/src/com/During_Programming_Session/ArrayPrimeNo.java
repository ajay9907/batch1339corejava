
package com.During_Programming_Session;

public class ArrayPrimeNo {

	public static void main(String[] args) {

		int arr[] = { 10, 23, 12, 4, 32, 43 };

		int PrimeArr[] = new int[arr.length];
		int k = 0;

		for (int i = 0; i < arr.length; i++) {

			int count = 0;

			for (int j = 1; j <= arr[i]; j++) {
				if (arr[i] % j == 0) {
					count++;
				}
			}

			if (count == 2) {
				PrimeArr[k] = arr[i];
				k++;
				System.out.println(arr[i] + " is Prime");
			} else {
				System.out.println(arr[i] + " is not Prime");
			}
		}

		System.out.println("Prime numbers stored in array:");

		for (int i = 0; i < k; i++) {
			System.out.println(PrimeArr[i]);
		}
	}
}
