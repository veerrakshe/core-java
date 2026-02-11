package EmployeeBenifitsExample;

public class EmployeeMain {
	public static void main(String[] args) {
		FullTimeEmployee F = new FullTimeEmployee();
		PartTimeEmployee P = new PartTimeEmployee();
		ContractEmployee C = new ContractEmployee();

		System.out.println("---FULL TIME EMPLOYEE DETAILS---");
		F.calculateSalary();
		F.getBenefits();
		System.out.println("---PART TIME EMPLOYEE DETAILS---");
		P.calculateSalary();
		P.getBenefits();
		System.out.println("---CONTRACT-BASED EMPLOYEE DETAILS---");
		C.calculateSalary();
		C.getBenefits();

	}

}
