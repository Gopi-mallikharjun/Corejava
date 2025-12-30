package com.constructors;

public class Laptop {

	String name;
	int ram;
	double price;
	String color;

	// 2-parameterized constructor called
	Laptop(String name, int ram) {
		this.name = name;
		this.ram = ram;
	}

	public Laptop(String name, int ram, double price, String color) {
		this.name = name;
		this.ram = ram;
		this.price = price;
		this.color = color;
	}

	Laptop() {
		System.out.println("No-arg constructor called !");
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		Laptop l1 = new Laptop("Dell", 16);
		l1.show();

		Laptop l2 = new Laptop("Victus", 21, 70000.00, "Black");
		l2.show();

		Laptop l3 = new Laptop();
		l3.show();

		System.out.println("Main method Ended");
	}

	void show() {
		System.out.println("*******************");
		System.out.println("Name of the laptop : " + name);
		System.out.println("RAM :" + ram);
		System.out.println("Price :" + price);
		System.out.println("Color : " + color);
	}

}
