package com.java;

public class FindLargestSmallestAnd2ndLargest {

	public static void main(String[] args) {
		int[] arr = { 23, 5, 1, 3, 7, 9, 12 };
		int lengthOfArray = arr.length;
		int largest = arr[0];
		int smallest = arr[0];
		int secondLargest = arr[0];

		for (int i = 0; i < lengthOfArray; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		System.out.println(largest + " " + secondLargest + " " + smallest);

	}

}
