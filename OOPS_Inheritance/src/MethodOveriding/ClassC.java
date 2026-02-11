package MethodOveriding;

public class ClassC extends ClassB {
	@Override
	public void m2() {
		System.out.println("Overrided Method M2 of Class B");
	}

	@Override
	public void m4() {
		System.out.println("Overrided Method M4 of Class B");
	}

	public void m6() {
		System.out.println("---M6 Method Of ClassC");
	}
}
