package LINEAR_SEARCH;

public class SearchIn2DArray {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2, 3 }, { 4, 5 }, { 6, 7, 8 } };
		int target = 5;

		System.out.println(searchElement(arr, target));
	}

	public static int searchElement(int arr[][], int target) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (target == arr[i][j]) {
					return i;
				}
			}

		}
		return -1;

	}
}
