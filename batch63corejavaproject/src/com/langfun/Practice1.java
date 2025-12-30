package com.langfun;

public class Practice1 {
	byte b;
	short s;
	int i;
	long l;
	float f;
	double d;
	char c;

	static void method1() {
		Practice1 t = new Practice1();
		t.b = 127;
		t.s = 32767;
		t.i = 2147483647;
		t.l = 922334587;
		t.f = 100;
		t.d = 1223456;
		t.c = 'v';
		System.out.println(t.b);
		System.out.println(t.s);
		System.out.println(t.i);
		System.out.println(t.l);
		System.out.println(t.f);
		System.out.println(t.d);
		System.out.println(t.c);

	}

	public static void main(String[] args) {

method1();

	}

}
