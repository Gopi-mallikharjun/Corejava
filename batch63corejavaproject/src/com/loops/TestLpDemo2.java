package com.loops;

//Q) WAP to print even 0 to 100
//and odd numbers 100 to 0.
public class TestLpDemo2 {

	
	
	static void printEvenOdd() {
	System.out.println("Even numbers : ");
	for (long i = 0; i <= 100; i++) {
		if (i % 2 == 0 && i != 0) {
			System.out.print(i + " ");
		}

	}

	System.out.println(" Odd numbers : ");
	for (long i = 100; i >= 0; i--) {
		if (i % 2 == 1 && i != 0) {
			System.out.print(i + " ");
		}

	}

	}
	public static void main(String[] args) {
		System.out.println("Main method started !");
		
		printEvenOdd();
		
		System.out.println("Main method ended !");
	}
}

//Q) WAP to print even and odd numbers.
//Q) WAP to print factors of a given number ..?
//Q) WAP to find the Given number is perfect or not ..?
//Q) WAP to print math table..?
//Q) WAP swap the values without using third variable ..?