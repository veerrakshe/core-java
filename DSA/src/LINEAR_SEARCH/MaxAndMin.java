package LINEAR_SEARCH;

public class MaxAndMin {
	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 60, 2, 230, 40, 32, 22, 43, 2000 };

		System.out.println("The Maximum Nubmer from this array is " + findMax(arr));
		System.out.println("The Minimum Nubmer from this array is " + findMin(arr));
	}

	public static int findMax(int arr[]) {
		int max = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}

	public static int findMin(int arr[]) {
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}

}
