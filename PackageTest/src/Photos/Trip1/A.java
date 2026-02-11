package Photos.Trip1;

import Photos.Trip2.*;

public class A {
	public int id = 10;

	public void M1() {
		System.out.println("---M1 Method---");

	}

	public static void main(String[] args) {
		A a = new A();
		System.out.println(a.id);
		System.out.println("---Calling Classs B");
		B b = new B();
		System.out.println(b.Name);
		b.M1();
	}
}
