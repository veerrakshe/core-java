package LINEAR_SEARCH;

public class ReturnIndex {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5, 6 };
		int target = 4;

		System.out.println(searchElement(arr, target));

	}

	public static int searchElement(int arr[], int target) {

		for (int i = 0; i < arr.length; i++) {
			if (target == arr[i]) {
				return i;
			}
		}
		return -1;
	}

}
