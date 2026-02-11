package ArrayExamples;

import java.util.Arrays;

public class Swapping {
	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40 };
		System.out.println(Arrays.toString(arr));
		swap(0, 3, arr);
		System.out.println(Arrays.toString(arr));

	}

	private static void swap(int index1, int index2, int[] arr) {
		// TODO Auto-generated method stub

		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;

	}

}
