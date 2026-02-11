package SORTING_ALGORITHUMS;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int arr[] = { 8, 1, 4, 3, 5, 2, 9 };

//		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		System.out.println("Original Array :- " + Arrays.toString(arr));

		bubbleSort(arr);

		System.out.println("Sorted Array :- " + Arrays.toString(arr));
	}

	private static void bubbleSort(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			int flag = 0;

			for (int j = 0; j < arr.length - 1 - i; j++) {

				if (arr[j] > arr[j + 1]) {
					int temp = arr[j + 1];
					arr[j + 1] = arr[j];
					arr[j] = temp;
					flag = 1;

				}

			}

			if (flag == 0) {

				break;// if no swapping happens break it after one pass for "SORTED ARRAY"
			}
		}

	}

}
