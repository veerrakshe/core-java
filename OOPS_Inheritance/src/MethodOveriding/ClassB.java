package MethodOveriding;

public class ClassB extends ClassA {
	@Override
	public void m2() {
		System.out.println("Overrided method M2 of ClassA");
	}

	@Override
	public void m3() {
		System.out.println("Overrided method M3 of ClassA");
	}

	public void m4() {
		System.out.println("M4 Method of ClassB");
	}

	public void m5() {
		System.out.println("M5 Method of ClassB");
	}

}
