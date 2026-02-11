package BasicCalculator;

public class EvenOdd {
	public static void main(String[] args) {
		int a = 10;
		switch (a % 2) {
		case 0:
			System.out.println("--Even Number--");
			break;
		case 1:
			System.out.println("--Odd Number--");
			break;
		}
	}
} 
