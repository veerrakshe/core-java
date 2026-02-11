package StudentMgtSystem;

public class College {
	public Student getStudentDetail() {
		System.out.println("---Single Data---");
		Student s = new Student(1, "Veer", "Pune");
		return s;
	}

	public AllStudent getAllStudentData() {
		Student stud1 = new Student(2, "Aditya", "Pune");
		Student stud2 = new Student(3, "Kshitij", "Pune");
		Student stud3 = new Student(4, "Aniket", "Alandi");
		AllStudent all = new AllStudent(stud1, stud2, stud3);
		return all;

	}
}
