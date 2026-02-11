package AbstractClass_Example1;

public abstract class Test {
	// There is constructor in abstract class to initialize global variable
	static int i = 10;

	public void m1() {
		System.out.println("Non Abstract Class");
	}

	abstract void m2();

}
