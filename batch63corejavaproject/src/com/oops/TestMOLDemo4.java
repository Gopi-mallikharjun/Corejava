package com.oops;

//Rule for MOL is :
//Note : Method signature = name of the method + arguments only but not return type.
//1)Method signature (name + arguments) should not be same.
public class TestMOLDemo4 {

	
	void main() {
		System.out.println("Main method started !");
		//addition(10,20);The method addition(int, float) is ambiguous for the type TestMOLDemo4
		addition(10, 15.5F);
		addition(10F , 15);


	}
	
	void addition(int a, float b) {
		System.out.println("addition with no arg void is return type");
	}
	
	void addition(float a, int b) {
		System.out.println("addition with no arg void is return type");
		
	}
	
//	Duplicate method addition() in type TestMOLDemo4
//	int addition() {
//		System.out.println("addition with no arg void is return type ");
//		return 10;
//	}

}
