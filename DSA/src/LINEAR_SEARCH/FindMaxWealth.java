package LINEAR_SEARCH;

public class FindMaxWealth {
	public static void main(String[] args) {
		int arr[][] = { { 1, 2, 3 }, { 5, 1, 6 }, { 1, 7, 8 } };

		maxWealth(arr);

	}

	public static void maxWealth(int arr[][]) {

		int ans = 0;

		for (int i = 0; i < arr.length; i++) {
			int sum = 0;

			for (int j = 0; j < arr[i].length; j++) {

				sum += arr[i][j];

			}

			if (sum > ans) {
				ans = sum;
			}

		}
		System.out.println(ans);

	}

}
