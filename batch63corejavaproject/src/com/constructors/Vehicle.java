package com.constructors;

class Scooty extends Vehicle {

	Scooty() {
		super(100000, "Ather");
		System.out.println("No arg constructor from scooty");
	}

	public static void main(String[] args) {
		System.out.println("Main method from Scooty");
		Scooty s1 = new Scooty();
		System.out.println(s1.price);
		System.out.println(s1.name);
	}
}

public class Vehicle {

	double price;
	String name;

	Vehicle(double price, String name) {
		System.out.println("Two arg constructor from vehicle");
		this.price = price;
		this.name = name;

	}

	Vehicle() {
		System.out.println("No arg constructor from vehicle");
	}

	public static void main(String[] args) {
		System.out.println("Main method from vehicle");

	}

}
