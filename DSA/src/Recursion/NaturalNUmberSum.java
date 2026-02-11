package Recursion;

public class NaturalNUmberSum {

	public static void main(String[] args) {
		int num = 5;

		System.out.println("The sum of " + num + " natural number is :- " + sum(num));
	}

	private static int sum(int num) {

		if (num == 1) {
			return 1;
		}

		return num + sum(num - 1);

	}

}
