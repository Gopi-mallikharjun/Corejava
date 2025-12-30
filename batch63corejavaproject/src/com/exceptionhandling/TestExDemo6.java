package com.exceptionhandling;

public class TestExDemo6 {

	public static void main(String[] args) {
		System.out.println("Main method started !");
		try {
			System.out.println("in try !");
			//System.out.println(0 / 0);//NaN (not a number)
			int a = 100 / 5;//2
			
			String s = "Srikanth";
			System.out.println(s.charAt(a));//i
		}catch(ArithmeticException ae) {
			System.err.println("in catch");
			System.err.println(ae.getMessage());
		}catch(StringIndexOutOfBoundsException ae) {
			System.err.println("in catch of SIOBE");
		}catch(Exception e) {
			System.err.println("in catch of E");
		}
		System.out.println("Main method ended ");


	}

}
