package BasicCalculator;

public class Calculator {
	public static void main(String[] args) {
		double a = 10, b = 20;
		int n = 4;
		System.out.println("---BASIC CALULATOR---");
		System.out.println("---A = 10 & B = 20---");
		switch (n) {
		case 1:
			System.out.println("ADDITION = " + (a + b));
			break;
		case 2:
			System.out.println("SUBSTRACTION = " + (a - b));
			break;
		case 3:
			System.out.println("MULTIPLICATION = " + (a * b));
			break;
		case 4:
			System.out.println("DIVISION = " + (a / b));
			break;
		}
	}

}
