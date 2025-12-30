package com.loops;

import java.util.Scanner;

//WAP to print reverse of a given number ..?
//WAP the given number is Palindrome or not ..?
//input : 456
//output : 654

//input : 675
//output : 576

//input : 121
//output : 121
public class TestLpDemo13 {
	
	static boolean isPalin(int an, int rn) {
		if(an == rn) {
			return true;
		}else {
			return false;
		}
		
	}
	
	// 4 5 6
	static int findReverseNumber(int n) {
		int rev = 0;// 6 65 654

		int r = 0;
		while (n > 0) {
			r = n % 10; // 456%10 --> 6, 45%10 --> 5, 4%10 --> 4
			n = n / 10; // 456/10 --> 45, 45/10 --> 4, 4/10 --> 0

			rev = rev * 10 + r;

		}
		return rev;
	}

	public static void main(String[] args) {
		System.out.println("Main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int reverseNumber = findReverseNumber(num);
		boolean isPalin = isPalin(num, reverseNumber);

		if (isPalin) {
			System.out.println("The given number is Palindrome ");
		} else {
			System.out.println("The given number is not a Palindrome ");
		}

		System.out.println("Reverse number of a given number : " + reverseNumber);
		sc.close();

	}

}
