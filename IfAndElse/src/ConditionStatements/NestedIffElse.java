package ConditionStatements;

public class NestedIffElse {

	public static void main(String[] args) {
		int age = 25;
		if (age >= 18) {

			if (age >= 21) {
				System.out.println("eligible for voting and driving");
			} else {
				System.out.println("eligible for voting and driving");

			}
		} else {
			System.out.println("Not eligible for both");
		}
	}
}
