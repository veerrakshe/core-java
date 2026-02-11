package ConditionStatements;

public class Divisible {
	public static void main(String[] args) {
		int i = 11;
		if (i % 5 == 0 && i % 3 == 0) {
			System.out.println(i + " is " + "DIVISIBLE BY BOTH 5 & 3");
		} else {
			if (i % 3 == 0) {
				System.out.println(i + " is " + "DIVISIBLE BY 3");
			} else {
				if (i % 5 == 0) {
					System.out.println(i + " is " + "DIVISIBLE BY 5");
				} else {
					System.out.println("NOT DIVISIBLE BY BOTH");
				}
			}
		}

	}
}
