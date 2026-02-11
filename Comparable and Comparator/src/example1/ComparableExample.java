package example1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableExample {
	public static void main(String[] args) {
		Employee emp1 = new Employee(101, "Veer", "Sector-16", 1000000.0);
		Employee emp2 = new Employee(12, "Aditya", "Pantnagar", 70000.0);
		Employee emp3 = new Employee(101, "Kshitij", "Sector-16", 500000.0);
		Employee emp4 = new Employee(101, "Aniket", "Pusad", 1000000.0);

		List<Employee> elist = new ArrayList<Employee>();

		Collections.addAll(elist, emp1, emp2, emp3, emp4);

		System.out.println("---Before Sorting---");

		for (Employee employee : elist) {
			System.out.println(employee);
		}

		Collections.sort(elist);

		System.out.println("---After Sorting---");

		for (Employee employee : elist) {
			System.out.println(employee);
		}

		System.out.println("---After Combine Sorting---");

		Collections.sort(elist, new EmployeeSortingIdAndSalary());

		for (Employee employee : elist) {
			System.out.println(employee);
		}
	}

}
