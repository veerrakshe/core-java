package LINEAR_SEARCH;

public class CountOccurence {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 1, 3, 1, 4, 1, 5 };
		int target = 1;

		int count = countOccurence(arr, target);

		System.out.println("The Number is Occured " + count + " times.");

	}

	public static int countOccurence(int arr[], int target) {

		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			if (target == arr[i]) {
				count++;
			}
		}
		return count;

	}

}
