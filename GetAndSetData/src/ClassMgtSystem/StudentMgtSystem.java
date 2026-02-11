package ClassMgtSystem;

public class StudentMgtSystem {
	public static void main(String[] args) {
		Student s = new Student();
		s.sname = "Veer";
		s.sid = 01;
		s.b.bname = "Batch 55";
		s.b.bid = 55;
		s.b.f.fname = "Nilesh Sir";
		s.b.f.fid = 01;
		s.b.f.c.cname = "'JAVA FULLSTACK'";
		s.b.f.c.cid = 01;

		System.out.println("---STUDENT COMPLETE DETAILS---");
		System.out.println("  Student Name = " + s.sname + "\n" + "  Student Id = " + s.sid + "\n" + "  Batch Name = "
				+ s.b.bname + "\n" + "  Batch Id = " + s.b.bid + "\n" + "  Faculty Name = " + s.b.f.fname + "\n"
				+ "  Faculty Id = " + s.b.f.fid + "\n" + "  Course Name = " + s.b.f.c.cname + "\n" + "  Course Id = "
				+ s.b.f.c.cid);
	}

}
