package com.a;

class DataType {
	private static final boolean True = false;
	byte b;
	short s;
	int i;
	long l;
	float f;
	double d;
	boolean flag;
	char c;
	String name = "Veer";

	public void m1() {
		byte b1 = 0;
		short s1 = 10;
		int i1 = 100;
		long l1 = 7020624142l;
		float f1 = 1.1f;
		double d1 = 100.111;
		boolean flag1 = True;
		char c1 = 'A';
		String name1 = "Veer";
		System.out.println(b1 + "\n" + s1 + "\n" + i1 + "\n" + l1 + "\n" + f1 + "\n" + d1 + "\n" + flag1 + "\n" + c1
				+ "\n" + name1);

	}

	public static void main(String[] args) {
		DataType d = new DataType();
//		System.out.println(d.b + "\n" + d.s + "\n" + d.i + "\n" + d.l + "\n" + d.f + "\n" + d.d + "\n" + d.flag + "\n"
//				+ d.c + "\n" + d.name);
//		int A = d.c;
//		System.out.println(A);
//		d.m1();
		System.out.println(d.c);

	}
}