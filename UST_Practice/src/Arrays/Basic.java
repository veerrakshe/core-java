package Arrays;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Basic {

	public static void main(String[] args) {
		int[] arr = { 7,1,6 };
		int[] arr2 = { 1, 2, 3, 4, 6, 7 };
		int[] arr3 = { 0, 1, 0, 3, 12 };


		System.out.println(max(arr));
		System.out.println(min(arr));
		reverse(arr);
		System.out.println(secondLargest(arr));
		removeDuplicates(arr);
		countEvenOdd(arr);
		missingNumber(arr2);
		mergeTwoArrays(arr, arr2);
		zeroEnd(arr3);
		maxiSubArray(arr2);
	}

	private static int max(int[] arr) {

		int max = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}

	private static int min(int[] arr) {

		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}

	private static void reverse(int[] arr) {

		int start = 0;
		int end = arr.length - 1;

		while (start < end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;

			start++;
			end--;

		}
		System.out.println(Arrays.toString(arr));
	}

	private static int secondLargest(int[] arr) {
		int max = 0;
		int secondMax = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {
				secondMax = max;
				max = arr[i];
			}
		}
		return secondMax;
	}

	private static void removeDuplicates(int[] arr) {

		Set<Integer> arr1 = new LinkedHashSet<Integer>();
		for (int num : arr) {
			arr1.add(num);
		}

		System.out.println(arr1);
	}

	private static void countEvenOdd(int[] arr) {

		int even = 0;
		int odd = 0;

		for (int i : arr) {
			if (i % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("Count of Even = " + even);
		System.out.println("Count of Odd = " + odd);
	}

	private static void missingNumber(int[] arr2) {
		int n = 7;

		int sum = n * (n - 1) / 2;
		int actualSum = 0;

		for (int i = 0; i < arr2.length - 1; i++) {

			actualSum += arr2[i];
		}

		int missingNumber = sum - actualSum;

		System.out.println(missingNumber);
	}

	private static void mergeTwoArrays(int[] arr, int[] arr2) {

		Set<Integer> newArray = new TreeSet<Integer>();

		for (int i : arr) {

			newArray.add(i);
		}

		for (int j : arr2) {

			newArray.add(j);
		}

		System.out.println(newArray);
	}

	private static void zeroEnd(int[] arr) {
		int index = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				arr[index++] = arr[i];
			}
		}
		while (index < arr.length) {
			arr[index++] = 0;
		}

		System.out.println(Arrays.toString(arr));
	}

	private static void maxiSubArray(int[] arr) {
		int maxSoFar = arr[0];
		int maxEndingHere = arr[0];

		for (int i = 1; i < arr.length; i++) {
			maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
			maxSoFar = Math.max(maxSoFar, maxEndingHere);
		}
		System.out.println(maxSoFar);
	}
}
