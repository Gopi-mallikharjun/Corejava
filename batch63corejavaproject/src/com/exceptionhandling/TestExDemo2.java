package com.exceptionhandling;

public class TestExDemo2 {

	public static void main(String[] args) {
		System.out.println("Main method started !");
		
		try {
			System.out.println(10.5/0);
			System.out.println("In try !!");
			System.out.println("Hello Jay");
			//return;
		}catch(Exception e) {
			System.err.println("In catch !!");
			System.err.println(e.toString());
		}
		
		System.out.println("Good morning !");
		System.out.println("Main method ended ! ");
	}

}
