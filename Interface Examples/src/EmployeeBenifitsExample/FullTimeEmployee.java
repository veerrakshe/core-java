package EmployeeBenifitsExample;

public class FullTimeEmployee implements Employee {

	@Override
	public void calculateSalary() {
		// TODO Auto-generated method stub
		System.out.println("Salary:- 100000");

	}

	@Override
	public void getBenefits() {
		// TODO Auto-generated method stub
		System.out.println("Benefits:- Health, Canteen Serivce");

	}

}
