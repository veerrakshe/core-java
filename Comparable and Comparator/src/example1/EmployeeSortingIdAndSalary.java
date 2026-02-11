package example1;

import java.util.Comparator;

public class EmployeeSortingIdAndSalary implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		if (o1.getEid() > o2.getEid()) {
			return 1;
		} else if (o1.getEid() < o2.getEid()) {
			return -1;
		} else if (o1.getEid() == o1.getEid()) {
			if (o1.getEsalary() > o2.getEsalary()) {
				return 1;
			} else if (o1.getEsalary() < o2.getEsalary()) {
				return -1;
			} else {
				return 0;
			}
		}
		return 0;

	}

}
