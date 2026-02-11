package doWhile;

public class Menu {
	public static void main(String[] args) {
		int i = 10;
		int choice = 2;
		boolean flag = true;
		do {
			System.out.println("---MENU DRIVEN---");
			System.out.println("1.Check Divisible by 5");
			System.out.println("2.Check Even no.");
			System.out.println("3.Check Odd no.");
			System.out.println("4.Check Divisible by 3");
			System.out.println("5.EXIT");
			switch (choice) {
			case 1:
				if (i % 5 == 0) {
					System.out.println("DIVISIBLE BY 5");
				} else {
					System.out.println("NOT DIVISIBLE BY 5");
				}
				flag = false;
				break;
			case 2:
				if (i % 2 == 0) {
					System.out.println("EVEN NO.");
				} else {
					System.out.println("NOT A EVEN NO.");
				}
				flag = false;
				break;
			case 3:
				if (i % 2 != 0) {
					System.out.println("ODD NO.");
				} else {
					System.out.println("NOT A ODD NO.");
				}
				flag = false;
				break;
			case 4:
				if (i % 3 == 0) {
					System.out.println("DIVISIBLE BY 3");
				} else {
					System.out.println("NOT DIVISIBLE BY 3");
				}
				flag = false;
				break;
			case 5:
				flag = false;

			}
		} while (flag);
	}

}
