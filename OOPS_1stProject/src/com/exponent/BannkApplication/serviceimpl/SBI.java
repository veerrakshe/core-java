package com.exponent.BannkApplication.serviceimpl;

import com.exponent.Bankapplication.service.*;

import java.util.Scanner;

import com.exponent.Bankapplication.Model.*;

public class SBI implements RBI {
	Scanner sc = new Scanner(System.in);
	Account a = new Account();

	@Override
	public void createAcccount() {
		System.out.println("ENTER YOUR ACCOUNT NUMBER :-");
		int accNo = sc.nextInt();
		a.setAccNumber(accNo);
		System.out.println("ENTER YOUR NAME :-");
		a.setAccountName(sc.next());
		System.out.println("ENTER YOUR AADHAR NUMBER :-");
		a.setAadharNumber(sc.next());
		System.out.println("ENTER YOUR PAN NUMBER :-");
		a.setPanNumber(sc.next());
		System.out.println("ENTER YOUR MAIN ID :-");
		a.setEmailId(sc.next());
		System.out.println("ENTER YOUR CONTACT NUMBER :-");
		a.setContactNumber(sc.nextLong());
		System.out.println("ENTER THE ACCOUNT OPENING AMOUNT :-");
		a.setAccountBalance(sc.nextDouble());
		System.out.println("YOUR ACCOUNT IS CREATED SUCCCESFULLY");

	}

	@Override
	public void showAccountDetails() {
		System.out.println("ENTER YOUR ACCOUNT NUMBER :-");
		int accNo = sc.nextInt();
		if (accNo == a.getAccNumber()) {
			System.out.println(a);
		} else {
			System.out.println("ENTER THE CORRECT ACCOUNT NUMBER");
		}

	}

	@Override
	public void showAccountBalance() {
		System.out.println("ENTER YOUR ACCOUNT NUMBER :-");
		int accNo = sc.nextInt();
		if (accNo == a.getAccNumber()) {
			System.out.println("CURRENT ACCOUNT BALANCE = " + a.getAccountBalance());
		} else {
			System.out.println("INVALID ACCOUNT NUMBER");
		}

	}

	@Override
	public void depositMoney() {
		System.out.println("ENTER ACCOUNT NUMBER :- ");
		int ac = sc.nextInt();
		if (ac == a.getAccNumber()) {
			System.out.println("ENTER DEPOSIT AMOUNT :-");
			double dm = sc.nextDouble();
			double updatedAmount = dm + a.getAccountBalance();
			System.out.println("UPDATED BALANCE = " + updatedAmount);
			a.setAccountBalance(updatedAmount);
		} else {
			System.out.println("INVALID ACCOUNT NUMBER");
		}

	}

	@Override
	public void withdrawMoney() {
		System.out.println("ENTER YOUR ACCOUNT NUMBER :-");
		int accNum = sc.nextInt();
		if (accNum == a.getAccNumber()) {
			System.out.println("ENTER WITHDRAW AMOUNT :-");
			double wm = sc.nextDouble();
			if (wm > a.getAccountBalance()) {
				System.out.println("INSUFFICIENT BALANCE");
			} else {
				System.out.println("WITHDRAW SUCCESFUL");
				double updateAmount = a.getAccountBalance() - wm;
				a.setAccountBalance(updateAmount);
			}
		} else {
			System.out.println("PLEASE ENTER CORRECT ACCOUNT NUMBER");
		}

	}

	@Override
	public void UpdateAcccountDetails() {
		System.out.println("ENTER ACCOUNT NUMBER :- ");
		int accnum = sc.nextInt();
		if (accnum == a.getAccNumber()) {
			boolean flag = true;
			while (flag) {
				System.out.println("------------------------------");
				System.out.println(" 1. UPDATE NAME               |");
				System.out.println(" 2. UPDATE CONTACT NUMBER     |");
				System.out.println(" 3. UPDATE EMAIL ID           |");
				System.out.println(" 4. EXIT                      |");
				System.out.println("------------------------------");
				System.out.println(" ENTER YOUR CHOICE :- ");
				int u = sc.nextInt();
				switch (u) {
				case 1:
					System.out.println("ENTER NEW NAME :-");
					a.setAccountName(sc.next());
					break;
				case 2:
					System.out.println("ENTER NEW CONTACT NUMBER :-");
					a.setContactNumber(sc.nextLong());
					break;
				case 3:
					System.out.println("ENTER NEW MAIL ID :-");
					a.setEmailId(sc.next());
					break;
				case 4:
					flag = false;
				default:
					System.out.println("INVALID CHOICE");
				}
			}
		} else {
			System.out.println("ENTER VALID ACCOUNT NUMBER");
		}

	}

}
