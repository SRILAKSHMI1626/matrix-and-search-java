package com.Matrix;

public class LowerBound {

	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 2, 3, 4, 5, 6, 7};
		int target = 2;

		// 1. Lower Bound
		int low = 0;
		int high = arr.length;
		int ans = arr.length;
		while (low < high) {
			int mid = low + (high - low) / 2;
			if (arr[mid] >= target) {
				ans = mid;
				high = mid;
			} else {
				low = mid + 1;
			}
		}
		int lowerBound = ans;
		System.out.println("Lower Bound index =" + lowerBound);

		// 2. Reset values for Upper Bound
		low = 0;
		high = arr.length;
		ans = arr.length;
		while (low < high) {
			int mid = low + (high - low) / 2;
			if (arr[mid] > target) {
				ans = mid;
				high = mid;
			} else {
				low = mid + 1;
			}
		}
		int upperBound = ans;
		System.out.println("Upper Bound index =" + upperBound);

		// 3. Count occurrences: upperBound - lowerBound
		int count = upperBound - lowerBound;
		System.out.println("Count=" + count);
	}

}