package Constructor;

public class A {
	A() {
		System.out.println("DEFAULT CONSTRUCTOR OF CLASS A");
	}

	public void m1() {
		System.out.println("---M1 METHOD OF CLASS A");
	}

	public static void main(String[] args) {
		A a = new A();
		a.m1();
		B b = new B();
		b.m2();
	}

}
