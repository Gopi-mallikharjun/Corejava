package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo6 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a week name: ");
		String day = sc.next();

		switch (day) {

		case "Mon" -> {
			System.out.println("Monday");
			System.out.println("Monday are lazy");
		}

		case "Tue" -> System.out.println("Tuesday");
		case "Wed" -> System.out.println("Wednesday");
		case "Thu" -> System.out.println("Thursday");
		case "Fri" -> System.out.println("Friday");
		case "Sat" -> System.out.println("Saturday");
		case "Sun" -> System.out.println("Sunday");
		default -> System.out.println("You entered wrong entry !!");
		}
		sc.close();

	}

}
