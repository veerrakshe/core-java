package StudentMgtSystem;

public class University {
	public static void main(String[] args) {
		College c = new College();
		Student s = c.getStudentDetail();
		System.out.println("---Single Data---");
		System.out.println("Student Id = " + s.sid);
		System.out.println("Student Name = " + s.sname);
		System.out.println("Student Address = " + s.saddress);
		System.out.println("---Multiple Data---");
		AllStudent all = c.getAllStudentData();
		System.out.println("Student Id = " + all.stud1.sid);
		System.out.println("Student Name = " + all.stud1.sname);
		System.out.println("Student Address = " + all.stud1.saddress);
		System.out.println("Student Id = " + all.stud2.sid);
		System.out.println("Student Name = " + all.stud2.sname);
		System.out.println("Student Address = " + all.stud2.saddress);
		System.out.println("Student Id = " + all.stud3.sid);
		System.out.println("Student Name = " + all.stud3.sname);
		System.out.println("Student Address = " + all.stud3.saddress);

	}

}
