package Project1;

public class MainClass {
	public static void main(String[] args) {
		Course c = new Course();
		c.setCid(1);
		c.setCname("Java");
		Faculty f1 = new Faculty();
		f1.setFid(01);
		f1.setFname("Nilesh Sir");
		f1.setC(c);
		Batch b = new Batch();
		b.setBid(55);
		b.setBname("Evening");
		b.setF(f1);

		Student s = new Student();
		s.setSid(01);
		s.setSname("Veer");
		s.setB(b);

		System.out.println("---Course Details---");
		System.out.println("  Course Id :- " + s.getB().getF().getC().getCid());
		System.out.println("  Course Name :- " + s.getB().getF().getC().getCname());
		System.out.println("---Faculty Details---");
		System.out.println("  Faculty Name :- " + s.getB().getF().getFname());
		System.out.println("  Faculty Id :- " + s.getB().getF().getFid());
		System.out.println("---Batch Details---");
		System.out.println("  Batch Name :- " + s.getB().getBid());
		System.out.println("  Batch Timing :- " + s.getB().getBname());
		System.out.println("---Student Details---");
		System.out.println("  Student Name :- " + s.getSname());
		System.out.println("  Student Id :- " + s.getSid());
	}

}
