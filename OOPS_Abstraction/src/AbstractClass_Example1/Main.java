package AbstractClass_Example1;

public class Main extends Test {

	@Override
	void m2() {
		// TODO Auto-generated method stub
		System.out.println("Overided Method Of Abstract Class");
	}

	public static void main(String[] args) {
		Main m = new Main();
		m.m1();
		m.m2();
		System.out.println(Test.i);
	}

}
