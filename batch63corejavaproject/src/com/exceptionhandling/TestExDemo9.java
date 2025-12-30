package com.exceptionhandling;

public class TestExDemo9 {
	
	void method1() {
		
		return;
	}

	public static void main(String[] args) {
		System.out.println("Main method started !!");
		
		try {
			System.out.println("in try ");
			System.out.println(10/0);
			return;
			//System.exit(0);
			
			
		}catch(Exception e) {
			System.err.println("in catch ");
			return;
			
			
		}finally {
			System.out.println("in finally1 ");
			//return;
		}
		
		//System.out.println("Main method ended !");

	}

}
