package SORTING_ALGORITHUMS;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

//		int arr[] = { 6, 5, 4, 3, 2, 1 };

		int arr[] = { 8, 1, 4, 3, 5, 2, 9 };

		System.out.println("Array before sorting :- " + Arrays.toString(arr));

		selection(arr);

		System.out.println("Array after sorting :- " + Arrays.toString(arr));
	}

	private static void selection(int arr[]) {

		for (int i = 0; i < arr.length; i++) {

			int lastIndex = arr.length - 1 - i;

			int max = findMax(arr, 0, lastIndex);

			int temp = arr[lastIndex];
			arr[lastIndex] = arr[max];
			arr[max] = temp;

		}
	}

	private static int findMax(int[] arr, int start, int lastIndex) {

		int max = start;

		for (int i = start; i <= lastIndex; i++) {
			if (arr[max] < arr[i]) {
				max = i;

			}
		}
		return max;

	}

}
