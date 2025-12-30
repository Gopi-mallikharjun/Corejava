package com.oops.abstraction;

public class TestDemo1 {
	
	int i;
	String name;
	
	TestDemo1(){
		System.out.println("no arg");
	}
	
	TestDemo1(int i,String name){
		this();
		System.out.println("Parm arg");
		//this();
	}
	
   public static void main(String args[]) {
	   System.out.println("Hello main method started !");
	   
	   TestDemo1 t1 = new TestDemo1(1,"sri");
	   
	   
   }
}
