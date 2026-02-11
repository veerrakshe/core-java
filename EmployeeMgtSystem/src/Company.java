
public class Company {
	public static void main(String[] args) {
		System.out.println("---SINGLE EMPLOYEE DEAILS---");
		Dept d = new Dept();
		Employee emp = d.addEmployeeDetails();
		System.out.println("  EID = " + emp.eid + "\n" + "  Ename = " + emp.name + "\n" + "  Salary = " + emp.salary);

		System.out.println("---MULTIPLE EMPLOYEE DETAILS---");

		AllEmployee E = d.getAllDetails();
		System.out.println("  EID = " + E.Aditya.eid + "\n" + "  Ename = " + E.Aditya.name + "\n" + "  Salary = "
				+ E.Aditya.salary);
		System.out.println("  EID = " + E.Kshitij.eid + "\n" + "  Ename = " + E.Kshitij.name + "\n" + "  Salary = "
				+ E.Kshitij.salary);
		System.out.println("  EID = " + E.Aniket.eid + "\n" + "  Ename = " + E.Aniket.name + "\n" + "  Salary = "
				+ E.Aniket.salary);
		System.out.println(
				"  EID = " + E.Tejas.eid + "\n" + "  Ename = " + E.Tejas.name + "\n" + "  Salary = " + E.Tejas.salary);
	}

}
