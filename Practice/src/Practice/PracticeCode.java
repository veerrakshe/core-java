package Practice;

public class PracticeCode {
	PracticeCode() {
		System.out.println("---DEFAULT CONSTRUCTOR CALLED---");
	}

	String Name = "Veer";

	public void m1() {
		System.out.println("--M1 MEHOD CALLED--");
		long phoneNo = 7020624142l;
		System.out.println("Phone number = " + phoneNo);
	}

	public static void main(String[] args) {
		PracticeCode pc = new PracticeCode();
		System.out.println("Name = " + pc.Name);
		pc.m1();
		PracticeCode pc1 = new PracticeCode();

	}
}
