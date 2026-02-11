package LINEAR_SEARCH;

public class LastOccurenceIndex {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 10, 10, 20 };

		int target = 10;

		System.out.println(LastOccurence(arr, target));

	}

	public static int LastOccurence(int arr[], int target) {

		for (int i = arr.length - 1; i >= 0; i--) {
			if (target == arr[i]) {
				return i;
			}
		}
		return -1;
	}

}
