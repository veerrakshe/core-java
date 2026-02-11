
public class Dept {

	public Employee addEmployeeDetails() {
		Employee e = new Employee();
		e.eid = 10;
		e.name = "Veer Rakshe";
		e.salary = 100000;

		return e;
	}

	public AllEmployee getAllDetails() {
		AllEmployee all = new AllEmployee();
		all.Aditya.eid = 11;
		all.Aditya.name = "Aditya";
		all.Aditya.salary = 100000;

		all.Kshitij.eid = 12;
		all.Kshitij.name = "Kshitij";
		all.Kshitij.salary = 100000;

		all.Aniket.eid = 13;
		all.Aniket.name = "Aniket";
		all.Aniket.salary = 100000;

		all.Tejas.eid = 14;
		all.Tejas.name = "Tejas";
		all.Tejas.salary = 100000;
		
		return all;
	}
	public MultipleDepartment getDeptDetail() {
		MultipleDepartment m = new MultipleDepartment();
		m.dept1.Aditya.eid = 12;
		m.dept1.Aditya.name ="Aditya";
		m.dept1.Aditya.salary = 0;
		
		
		m.dept2.Aniket.eid = 13;
		m.dept2.Aniket.name = "Aniket";
		m.dept2.Aniket.salary = 10000;
		
		return m;
	}

}
