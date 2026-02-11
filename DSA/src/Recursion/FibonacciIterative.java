package Recursion;

public class FibonacciIterative {

	public static void main(String[] args) {

		int n = 5;
		System.out.println("The " + n + "th Fibonacci number is :- " + fibonacci(n));
	}

	private static int fibonacci(int n) {
		
		if(n == 0 || n == 1) {
			return n;
		}

		int a = 0;
		int b = 1;
		for(int i = 2; i<=n; i++) {
			
			int next = a+ b;
			a = b;
			b = next;
		}
		return b;
		
		
	}
}
