package com.oops.inheritance;

public class TestStaticDemo {

	public static void method1(int i) {
		System.out.println("Method1 from parent ");
		System.out.println("i value :" + i);
	}
	
	public static void main(String[] args) {
		
		System.out.println("Main method called from TestStaticDemo");
	}

}

 class TestStaticDemo1 extends TestStaticDemo{

		public static void method1(int i) {
			System.out.println("Method1 from child ");
			System.out.println("i value :" + i);
		}
	 
	public static void main(String[] args) {
		
		System.out.println("Main method called from TestStaticDemo1");
		
		TestStaticDemo1.method1(10);
	}
}
 