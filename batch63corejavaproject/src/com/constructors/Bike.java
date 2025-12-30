package com.constructors;

public class Bike {
	String name;
	double price;

	// no-arg constructor
	Bike() {
		this.name = "unknown";
		price = 100;

	}
	
	//parameterized constructor
	Bike(String name1, double price){
		name = name1;
		this.price = price;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started !");

		Bike b = new Bike();
		b.display();
		
		Bike b1 = new Bike();
		b1.name = "Ninja";
		b1.price = 8900000;
		b1.display();
		
		Bike b2 = new Bike("Yamaha-Fz-s",200000.00);
		b2.display();
		
		Bike b3 = new Bike("RE-GT",350000.00);
		b3.display();
	}

	void display() {
		System.out.println("***************");
		System.out.println(name);
		System.out.println(price);

	}

}
