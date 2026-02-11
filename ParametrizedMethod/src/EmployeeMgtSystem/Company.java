package EmployeeMgtSystem;

public class Company {
	public void displayEmployeeDetail(Employee e) {
		System.out.println("---Single Employee Data---");
		System.out.println("Employee Id = " + e.eid);
		System.out.println("Employee Name = " + e.ename);
		System.out.println("Employee Salary = " + e.salary);

	}

	public void displayAllEmployeeDetails(AllEmployee all) {
		System.out.println("---Multiple Employee Data---");
		System.out.println("Employee Id = " + all.e1.eid);
		System.out.println("Employee Name = " + all.e1.ename);
		System.out.println("Employee Salary = " + all.e1.salary);
		System.out.println("Employee Id = " + all.e2.eid);
		System.out.println("Employee Name = " + all.e2.ename);
		System.out.println("Employee Salary = " + all.e2.salary);
		System.out.println("Employee Id = " + all.e3.eid);
		System.out.println("Employee Name = " + all.e3.ename);
		System.out.println("Employee Salary = " + all.e3.salary);

	}

	public static void main(String[] args) {
		Dept d = new Dept();
		d.getEmployeeData();
		d.getAllEmployeeData();
//		Company c = new Company();
//		c.displayEmployeeDetail(null);
//		c.displayAllEmployeeDetails(null);
	}

}
