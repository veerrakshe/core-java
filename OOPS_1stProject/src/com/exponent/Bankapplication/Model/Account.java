package com.exponent.Bankapplication.Model;

public class Account {
	private int accNumber;
	private String accountName;
	private String aadharNumber;
	private String panNumber;
	private long contactNumber;
	private String emailId;
	private double accountBalance;

	public int getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(int accNumber) {
		this.accNumber = accNumber;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}

	@Override
	public String toString() {
		System.out.println(
				" -----------------------------------------------------------------------------------------------------------------");
		System.out.println(
				"| Account Number | Account Name | Aadhar Number | PAN Number | Contact Number | Email ID           | Balance    |");
		System.out.println(
				" -----------------------------------------------------------------------------------------------------------------");
		System.out.printf("| %-14s | %-12s | %-13s | %-10s | %-15s | %-18s | %-10.2f |\n", accNumber, accountName,
				aadharNumber, panNumber, contactNumber, emailId, accountBalance);
		System.out.println(
				" -----------------------------------------------------------------------------------------------------------------");
		return "";
	}

}
