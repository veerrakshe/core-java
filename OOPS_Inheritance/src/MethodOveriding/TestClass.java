package MethodOveriding;

public class TestClass {
	public static void main(String[] args) {
		ClassA a = new ClassA();
		a.m1();
		a.m2();
		a.m3();

		ClassA a1 = new ClassB();
		a1.m1();
		a1.m2();
		a1.m3();

		ClassA a2 = new ClassC();
		a2.m1();
		a2.m2();
		a2.m3();

		ClassB b = new ClassB();
		b.m1();
		b.m2();
		b.m3();
		b.m4();
		b.m5();

		ClassB b1 = new ClassC();
		b1.m1();
		b1.m2();
		b1.m3();
		b1.m4();
		b1.m5();

		ClassC c = new ClassC();
		c.m1();
		c.m2();
		c.m3();
		c.m4();
		c.m5();
		c.m6();
	}

}
