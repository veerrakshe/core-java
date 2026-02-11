package Constructor;

public class B {
	B() {
		System.out.println("DEAFULT CONSTRUCTOR OF CLASS B");

	}

	public void m2() {
		System.out.println("---M2 METHOD OF CLASS B---");
		C c = new C();
		c.m3();
	}
}
