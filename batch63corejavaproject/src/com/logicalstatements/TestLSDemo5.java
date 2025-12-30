package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();// 7

		switch (jno) {
		case 7:
			System.out.println("MSD");
			System.out.println("Great wicket keeper !!");
			break;

		case 18:
			System.out.println("Virat Kohli");
			System.out.println("He is a Run Machine !!");
			break;

		case 99:
			System.out.println("Aswin");
			System.out.println("He is a good spinner !!");
			break;

		case 8:
			System.out.println("Jadeja");
			System.out.println("He is a good all-rounder");
			break;

		default:
			System.out.println("With this jersey number no player is available !!");

		}
		sc.close();
	}

}
