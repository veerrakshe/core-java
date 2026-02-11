package MethodOverloading;

public class Example1 {
	public void m1(int i) {
		System.out.println("Single Parameter method");
		System.out.println(i);
	}

	public void m1(int i, int j) {
		System.out.println("Double Parameter Over Loaded Method");
		System.out.println(i);
		System.out.println(j);
	}

	public void m1(String s, double d) {
		System.out.println("Two Parameter Over Loaded Method");
		System.out.println(s);
		System.out.println(d);
	}

	public void m1(boolean b, float f) {
		System.out.println("Two Parameter Over Loaded Method");
		System.out.println(b);
		System.out.println(f);
	}

	public static void main(String[] args) {
		Example1 ex1 = new Example1();
		ex1.m1(10);
		ex1.m1(11, 12);
		ex1.m1("Veer", 1.1);
		ex1.m1(false, 1.2f);

	}
}
