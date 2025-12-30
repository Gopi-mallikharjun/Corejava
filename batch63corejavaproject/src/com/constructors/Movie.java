package com.constructors;

//Copy constructor

public class Movie {

	String name;
	String director;
	String hero;
	String heroine;
	double budget;

	private Movie() {
		System.out.println("No arg constructor called ");
	}

	Movie(String director) {
		this.director = director;

	}

	Movie(Movie m, String hero, double budget) {// m2
		this.director = m.director;// m2
		this.hero = hero;
		this.budget = budget;
	}

	Movie(Movie m, String name, String heroine) {
		this.name = name;
		this.director = m.director;
		this.hero = m.hero;
		this.heroine = heroine;
		this.budget = m.budget;

	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		Movie m1 = new Movie();
		m1.show();

		Movie m2 = new Movie("S S Rajmouli");
		m2.show();

		Movie m3 = new Movie(m2, "Mahesh babu", 5000000000.00);
		m3.show();
		// m3.hero = "Gopi";

		Movie m4 = new Movie(m3, "James Bond 007", "Bhagya sree");
		m4.show();

		System.out.println("Main method ended ! ");

	}

	void show() {
		System.out.println("******* Movie info ************");
		System.out.println("Name of the movie : " + name);
		System.out.println("Director of the movie : " + director);
		System.out.println("Hero of the movie : " + hero);
		System.out.println("Heroine of the movie : " + heroine);
		System.out.println("Budegt of the movie : " + budget);

	}

}
