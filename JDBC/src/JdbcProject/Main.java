package JdbcProject;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserService m = new Implementation();
		boolean flag = true;
		do {
			System.out.println("-------------------MENU-----------------------");
			System.out.println("1.INSERT USER");
			System.out.println("2.DISPLAY USER");
			System.out.println("3.UPDATE USER");
			System.out.println("4.DELETE USER");
			System.out.println("5.DISPLAY USER IN DESCENDING ORDER OF SALARY");
			System.out.println("6.DISPLAY USER IN ASCENDING ORDER OF AGE");
			System.out.println("7.EXIT");
			System.out.println("-----------------------------------------------");

			System.out.println("                                               ");

			System.out.println("ENTER YOUR CHOICE:- ");

			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				m.addUser();
				break;
			}
			case 2: {
				m.displayUser();
				break;
			}
			case 3: {
				m.updateUser();
				break;
			}
			case 4: {
				m.deleteUser();
				break;
			}
			case 5: {
				m.diplayUserInDescUsingSalary();
				break;
			}
			case 6: {
				m.displayUserInAscUsingUserAge();
				break;
			}
			case 7: {
				flag = false;
				sc.close();
				m.closeConnection();
				System.out.println("THANK YOU!!!!");

				break;
			}
			default:
				System.out.println("⚠️ Invalid choice! Please select a number between 1 and 7.");
			}
		} while (flag);

	}

}
