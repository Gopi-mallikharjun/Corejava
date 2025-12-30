package com.loops;

import java.util.Scanner;

//Note : Whenever we are working with numbers, we must need to
//get remainder maximum times.
//Remainder will give the last digit of a given number.
//Quotient will give the first digits.

//WAP to find Sum of the digits of a Given number.
//input : 123
//output : 6

//input : 3456
//output : 18
public class TestLpDemo12 {

	static int findDigitSum(int n) {
		int sum = 0;
		int r = 0;
		while (n != 0) //n>0
		{ // 123!=0
			r = n % 10; // 123%10 --> 3 2 1 Remainder //10)123(12  10)12(1
			                                             //120        10
			                                             //----      ----
			                                             // 3          2
			n = n / 10; // 123/10 --> 12 1 0 Quotient

			sum = sum + r;
		}

		return sum;
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int sumofDigits = findDigitSum(num);

		System.out.println("Sum of all the digits from a given number is : " + sumofDigits);

		System.out.println("Main method ended !");
		sc.close();
	}

}
