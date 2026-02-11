package Recursion;

public class FibonacciSeries {
	public static void main(String[] args) {
		int n = 4;

		System.out.println("The " + n + "th Fibonacci number is :- " + fibonacci(n));
	}

	private static int fibonacci(int n) {

		if (n == 0 || n == 1) {
			return n;
		}
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
}
