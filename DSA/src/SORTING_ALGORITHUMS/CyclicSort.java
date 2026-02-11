package SORTING_ALGORITHUMS;

import java.util.Arrays;

public class CyclicSort {

	public static void main(String[] args) {

		int[] arr = { 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 };

		System.out.println("Before Sorting :- " + Arrays.toString(arr));

		cyclic(arr);

		System.out.println("After Sorting :- " + Arrays.toString(arr));
	}

	static void cyclic(int[] arr) {

		int i = 0;
		while (i < arr.length) {

			int index = arr[i] - 1;
			if (arr[i] != arr[index]) {
				swap(arr, i, index);
			} else {
				i++;
			}

		}

	}

	private static void swap(int[] arr, int i, int index) {
		int temp = arr[i];
		arr[i] = arr[index];
		arr[index] = temp;

	}

}
