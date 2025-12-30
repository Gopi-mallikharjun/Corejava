package com.constructors;

public class Person {
	String id;
	String name;
	
	Person(){
		this("3c","Srikanth");
		
		System.out.println("No arg constructor called from Person");
	}
	
	Person(String id,String name){
		//this();
		System.out.println("Two arg constructor called from Employee");
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		System.out.println("Main method started from Person");

	}

}

class Employee extends Person {
	
	Employee(){
		//super("2a","Gopi");
		System.out.println("No arg constructor called from Employee");
	}
	
	Employee(String id , String name){
		this();
		System.out.println("2-arg parameterized constructor called !");
		this.id = id;
		this.name = name;
		
	}
	public static void main(String[] args) {
		System.out.println("Main method started from Employee");
		
		Employee e = new Employee();
		System.out.println(e.id);
		System.out.println(e.name);
		
//		Employee e1 = new Employee();
//		System.out.println(e1.id);
//		System.out.println(e1.name);
		
	}
}