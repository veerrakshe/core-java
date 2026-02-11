package com.exponent.Bankapplication.Controller;

import com.exponent.BannkApplication.serviceimpl.*;
import com.exponent.Bankapplication.service.*;
import java.util.Scanner;

public class AdminClass {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		RBI r = new SBI();
		boolean flag = true;
		while (flag) {
			System.out.println(" -----------------------------------------------------");
			System.out.println("|              *****WELCOME TO SBI*****               |");
			System.out.println(" -----------------------------------------------------");
			System.out.println("| 1: CREATE BANK ACCOUUNT                             |");
			System.out.println("| 2: SHOW ACCOUNT DETAILS                             |");
			System.out.println("| 3: SHOW ACCOUNT BALANCE                             |");
			System.out.println("| 4: WITHDRAW MONEY                                   |");
			System.out.println("| 5: DEPOSIT MONEY                                    |");
			System.out.println("| 6: UPDATE ACCOUNT DETAILS                           |");
			System.out.println("| 7: EXIT                                             |");
			System.out.println(" -----------------------------------------------------");

			System.out.println("ENTER A CHOICE BETWEEN 1 TO 7 :");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				r.createAcccount();
				break;
			case 2:
				r.showAccountDetails();
				break;
			case 3:
				r.showAccountBalance();
				break;
			case 4:
				r.withdrawMoney();
				break;
			case 5:
				r.depositMoney();
				break;
			case 6:
				r.UpdateAcccountDetails();
				break;
			case 7:
				flag = false;
				break;
			default:
				System.out.println("INVALID NUMBER ENTERED");
				break;
			}
		}

	}
}
