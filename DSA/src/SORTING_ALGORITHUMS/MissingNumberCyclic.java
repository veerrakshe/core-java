package SORTING_ALGORITHUMS;

public class MissingNumberCyclic {

	public static void main(String[] args) {

		int[] arr = { 9,6,4,2,3,5,7,0,1 };

		System.out.println(cyclic(arr));
	}

	static int cyclic(int[] arr) {

		int i = 0;
		while (i < arr.length) {

			int correctIndex = arr[i];
			if (arr[i] < arr.length && arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			} else {
				i++;
			}
		}
		for (int index = 0; index < arr.length; index++) {
			if (arr[index] != index) {
				return index;
			}
		}

		return arr.length;

	}

	private static void swap(int[] arr, int i, int correctIndex) {
		int temp = arr[i];
		arr[i] = arr[correctIndex];
		arr[correctIndex] = temp;

	}

}
