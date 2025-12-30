package com.oops;

import java.util.Scanner;

//WAP to find the Areas of Rectangle, Triangle, Circle, Square.
public class TestMOLDemo3 {

	//instance method
	void main() {
		 System.out.println("Main method started !");
		 Scanner sc = new Scanner(System.in);
		 sc.close();
		 System.out.println("Enter a side :");
		 float side = sc.nextFloat();
		 double arSq = getArea(side);
		 System.out.println("Area od Square is : " + arSq);
		 
		 System.out.println("Enter a length value : ");
		 long length = sc.nextLong();
		 System.out.println("Enter a breadth value : ");
		 long breadth = sc.nextLong();
		 double arRec = getArea(length,breadth);
		 System.out.println("Area of Rectangle is : " + arRec);
		 
		 System.out.println("Enter a radius : ");
		 double radius = sc.nextDouble();
		 double arCi = getArea(radius);
		 System.out.println("Area of Circle is : " + arCi);
		 
		 System.out.println("Enter a base value : ");
		 float base = sc.nextFloat();
		 System.out.println("Enter a height value : ");
		 double height = sc.nextDouble();
		 double arTr = getArea(base,height);
		 System.out.println("Area of Triangle is : " + arTr);

	}

	
	// Get Area of Square
	double getArea(float side) {
		return side * side;

	}

	// get Area of Rectangle
	double getArea(long length, long breadth) {
		return length * breadth;
	}

	// get Area of Circle
	double getArea(double radius) {
		return Math.PI * radius * radius;
	}

	// get Area of Triangle
	double getArea(float base, double height) {
		return 0.5 * base * height;
		
	}

	
}
