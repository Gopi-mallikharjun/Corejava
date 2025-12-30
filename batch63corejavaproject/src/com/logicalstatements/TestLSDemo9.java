package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo9 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Day :");
		String day = sc.next();

		switch (day) {
		case "Monday" -> {
			System.out.println("Enter a session:");
			String session = sc.next();
			System.out.println("Monday are lazy but srikanth sir session we should not miss");

			switch (session) {
			case "Morning" -> System.out.println("We should listen the classes");
			case "Afternoon" -> System.out.println("Attend the labs");
			case "Evening" -> System.out.println("Repeat the practice !");
			}
		}
		case "Tuesday" -> System.out.println("Routine day");
		case "Wednesday" -> System.out.println("Routine day");
		case "Thursday" -> System.out.println("Routine day");
		case "Friday" -> System.out.println("Routine day");
		case "Saturday" -> {
			System.out.println("Enter a session:");
			String session = sc.next();
			System.out.println("Special day in Vcube will helpful for a get a job");
			switch (session) {
			case "Morning" -> System.out.println("We should not miss Exams");
			case "Afternoon" -> System.out.println("We should not Mockup interviews ");
			case "Evening" -> System.out.println("No classes we can plan for movie ");
			}
		}

		}
	}

}
