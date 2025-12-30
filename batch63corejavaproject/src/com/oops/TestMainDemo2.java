package com.oops;

public class TestMainDemo2 {

	 void main() {
		System.out.println("Main method started from TestMainDemo2 !");
	}
}
//	 public static void main(String args[]) {
//			System.out.println("Main method started from TestMainDemo2 with args ");
//			
//			TestMainDemo2 t = new TestMainDemo2();
//			t.main();
//		}

	 class TestMainDemo3 extends TestMainDemo2{
        @Override
		 void main() {
			System.out.println("Main method started from TestMainDemo2 overrided method!");
		}
	 }
