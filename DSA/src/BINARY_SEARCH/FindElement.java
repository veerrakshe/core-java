package BINARY_SEARCH;

public class FindElement {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 5, 6, 7, 8 };

		int target = 7;

		System.out.println("Element found at index :- " + findElement(arr, target));
	}

	private static int findElement(int[] arr, int target) {

		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			int mid = (start + end) / 2;

			if (target < arr[mid]) {
				end = mid - 1;
			} else if (target > arr[mid]) {
				start = mid + 1;
			} else {
				return mid;
			}
		}
		return -1;
	}

}
