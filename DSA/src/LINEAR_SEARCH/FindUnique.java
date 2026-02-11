package LINEAR_SEARCH;

public class FindUnique {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90 };

		System.out.println("Is there any Duplicate number in this array :- " + uniqueOrNot(arr));

	}

	public static boolean uniqueOrNot(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					return true;
				}
			}

		}
		return false;
	}

}
