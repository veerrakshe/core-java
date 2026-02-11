package SORTING_ALGORITHUMS;

public class DuplicateNumberCyclic {

	public static void main(String[] args) {

		int[] arr = { 1, 3, 4, 2, 2 };

		System.out.println(cyclic(arr));
	}

	static int cyclic(int[] arr) {

		int i = 0;
		while (i < arr.length) {

			int index = arr[i] - 1;
			if (arr[i] != arr[index]) {
				swap(arr, i, index);
			} else {

				if (i != index) {
					return arr[i];
				}
				i++;
			}

		}
		return -1;

	}

	private static void swap(int[] arr, int i, int index) {
		int temp = arr[i];
		arr[i] = arr[index];
		arr[index] = temp;

	}

}
