package WhileLoops;

public class DivisibleBy3Or5 {

	public static void main(String[] args) {
		int i = 0;
		while (i <= 30) {
			if (i % 5 == 0) {
				System.out.println(i + " is divisible by 5");
			} else {
				System.out.println(i + " is not divisible by 5");
			}
			i++;
		}
	}

}
