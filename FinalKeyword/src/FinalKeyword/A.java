//Final = Keyword;
//Finally = Block;
//Finalyse = Method;

package FinalKeyword;

public final class A {// Cannot extend the Class
	final int i = 10;// Cannot change the value of variable
	final int v;

	A() {
		v = 100;// IF not assigned value to final Variable we can Assign it in Constructor
	}

	public final void m1(final int i) {// Cannot change the value in method
		System.out.println("--Final Method--");// Cannot Override the method

	}

	public static void main(String[] args) {
		final A a = new A();// cannot Reassign Memory
		a.m1(10);

	}

}
