package Numbers;

public class Logic {

	public static void main(String[] args) {
//		factorial();
//		fibonacci();
		isPrime();
		amstrongNumber();
	}

	private static void factorial() {

		int n = 5;
		int fact = 1;

		for (int i = 1; i <= n; i++) {

			fact *= i;

		}
		System.out.println(fact);
	}

	public static void fibonacci() {

		int n = 10;

		int a = 0;
		int b = 1;
		int c = 0;
		System.out.println(a);
		System.out.println(b);

		for (int i = 2; i <= n; i++) {

			c = a + b;

			System.out.println(c);

			a = b;
			b = c;
		}
	}

	public static void isPrime() {

		int n = 10;
		boolean isPrime = true;

		for (int i = 1; i <= n; i++) {

			for (int j = 2; j < Math.sqrt(i); j++) {

				if (i % j == 0) {
					isPrime = false;
					break;
				}
			}

			if (isPrime) {
				System.out.println(i + " is Prime");
			}
		}
	}

	public static void amstrongNumber() {
		int num = 153;
		int temp = num;
		int sum = 0;

		while (temp > 0) {
			int digit = temp % 10;
			sum += digit * digit * digit;
			temp /= 10;
		}

		System.out.println(sum == num);

	}
	
}
