package com.constructors;

public class Customer {

	int age;
	int cid;
	String cname;
	long phone;

	Customer() {
		this(18);// Constructor calling within the class
		System.out.println("No arg constructor called");
	}

	Customer(int age) {
		this(age, 1);// Constructor calling within the class
		System.out.println("1-arg parameterized constructor !");
		this.age = age;
	}

	Customer(int age, int cid) {

		// Constructor call must be the first statement in a constructor

		// this();//Recursive constructor invocation Customer()

		this(age, cid, "Unknown", 999999999L);
		System.out.println("2-arg parameterized constructor !");
		this.age = age;
		this.cid = cid;
	}

	public Customer(int age, int cid, String cname, long phone) {
		this.age = age;
		this.cid = cid;
		this.cname = cname;
		this.phone = phone;
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		Customer c1 = new Customer();
		c1.display();

		Customer c2 = new Customer(22);
		c2.display();

		System.out.println("Main method Ended !");
	}

	void display() {
		
		System.out.println("*********************");
		System.out.println("Age : " + age);
		System.out.println("Customer ID : " + cid);
		System.out.println("Customer Name : " + cname);
		System.out.println("Phone : " + phone);

	}

}
