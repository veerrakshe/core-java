package EmployeeBenifitsExample;

public class PartTimeEmployee implements Employee {

	@Override
	public void calculateSalary() {
		// TODO Auto-generated method stub
		System.out.println("Salary:- 50000");

	}

	@Override
	public void getBenefits() {
		// TODO Auto-generated method stub
		System.out.println("Benefits:- Canteen Service");

	}

}
