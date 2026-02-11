package ConditionStatements;

public class BankingUsingComparisonOperator {
	public static void main(String[] args) {
		int accBalance = 100000;
		int withdrawAmount = 5000000;
		if (accBalance >= withdrawAmount) {
			System.out.println("---Succesfull Transaction---");
		} else {
			System.out.println("---Insufficient Balance---");
		}
	}

}
