package com.returntype;

public class Student {

	public byte getStandard() {
		byte standard = 10;
		return standard;
	}

	public short getRollno() {
		short Rollno = 74;
		return Rollno;
	}

	public int getPrn() {
		int PRN = 40001;
		return PRN;
	}

	public long getMobileno() {
		long Mobileno = 7020624142l;
		return Mobileno;
	}

	public float getMarks() {
		float Marks = 45.5f;
		return Marks;
	}

	public double getPercentage() {
		double Percentage = 96.19191d;
		return Percentage;
	}

	public boolean getAttendence() {
		boolean Present = true;
		return Present;
	}

	public char getDivision() {
		char Division = 'A';
		return Division;
	}

	public String getName() {
		String Name = "Veer Rakshe";
		return Name;
	}

	public Mobile getDetail() {
		Mobile m = new Mobile();
		return m;

	}

	public static void main(String[] args) {
		Student s = new Student();
		byte Standard = s.getStandard();
		short Rollno = s.getRollno();
		int PRN = s.getPrn();
		long Mobileno = s.getMobileno();
		float Marks = s.getMarks();
		double Percentage = s.getPercentage();
		boolean Attendence = s.getAttendence();
		char Division = s.getDivision();
		String Name = s.getName();
		System.out.println("STANDARD = " + Standard + "\n" + "ROLL NO = " + Rollno + "\n" + "PRN = " + PRN + "\n"
				+ "MOBILE NO. = " + Mobileno + "\n" + "MARKS = " + Marks + "\n" + "PERCENTAGE" + Percentage + "\n"
				+ "ATTENDENCE = " + Attendence + "\n" + "DIVISION = " + Division + "\n" + "NAME = " + Name);
		Mobile m = s.getDetail();
		System.out.println("---CUSTOM CLASS(RETURN TYPE)---");
		System.out.println("MOBILE NAME = " + m.Name + "\n" + "PRICE = " + m.Price + "\n" + "DISCOUNT = " + m.Discount
				+ "\n" + "RAM = " + m.Ram);
	}
}
