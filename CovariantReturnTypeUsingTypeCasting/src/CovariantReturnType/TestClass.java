package CovariantReturnType;

public class TestClass {
	public P testClass() {
		R r = new R();
		return r;
	}

	public static void main(String[] args) {
		TestClass t = new TestClass();
		R r = (R) t.testClass();
		System.out.println(r.i);
		System.out.println(r.j);
		System.out.println(r.k);
		r.m1();
		r.m2();
		r.m3();
	}

}
