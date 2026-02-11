package Recursion;

public class Factorial {

	public static void main(String[] args) {

		int num = 5;

		System.out.println("The answer of " + num + " factorial is :- " + factoiral(num));

	}

	private static int factoiral(int num) {

		if (num == 1) {
			return 1;
		}
		return num * factoiral(num - 1);

	}

}
