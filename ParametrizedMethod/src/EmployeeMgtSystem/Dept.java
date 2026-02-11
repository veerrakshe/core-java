package EmployeeMgtSystem;

public class Dept {
	public void getEmployeeData() {
		Employee e = new Employee();
		e.eid = 1;
		e.ename = "Veer";
		e.salary = 10000;
		Company c = new Company();
		c.displayEmployeeDetail(e);
	}

	public void getAllEmployeeData() {
		AllEmployee all = new AllEmployee();
		all.e1.eid = 2;
		all.e1.ename = "Aditya";
		all.e1.salary = 10000;

		all.e2.eid = 3;
		all.e2.ename = "Aniket";
		all.e2.salary = 10000;

		all.e3.eid = 4;
		all.e3.ename = "Kshitij";
		all.e3.salary = 10000;

		Company c = new Company();
		c.displayAllEmployeeDetails(all);
	}

}
