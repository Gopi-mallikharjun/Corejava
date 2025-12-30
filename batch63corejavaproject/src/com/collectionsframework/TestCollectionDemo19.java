package com.collectionsframework;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TestCollectionDemo19 {

	public static void main(String[] args) {
		System.out.println("Main method started !");

		NavigableSet<Integer> ns = new TreeSet<>();
		ns.add(300);
		ns.add(200);
		ns.add(100);
		//ns.add(400);
		ns.add(700);
		//ns.add(500);
		ns.add(200);
		ns.add(800);
//		ns.add("Srikanth");
		
		System.out.println(ns.descendingSet());
		
		//Returns the least element in this set greater than or
		//equal to the given element, or null if there is no such element.
		System.out.println(ns.ceiling(400));//400 //500 //700
		
		//Returns the greatest element in this set less than or 
		//equal to the given element, or null if there is no such element.
		System.out.println(ns.floor(600));//400 --> 300 //100 --> 100 //50 --> null
		
		//Returns the least element in this set strictly greater than 
		//the given element, or null if there is no such element.
		System.out.println(ns.higher(500));//700 //700 --> 800
		
		//Returns the greatest element in this set strictly less than 
		//the given element, or null if there is no such element.
		System.out.println(ns.lower(200));//100

		System.out.println("**********************");
		System.out.println(ns.first());
		System.out.println(ns.last());
		System.out.println(ns.subSet(100, 400));//100 200 300 
		
		//Returns a view of the portion of this 
		//set whose elements are strictly less than toElement.
		System.out.println(ns.headSet(400));//100 200 300
		
		//Returns a view of the portion of this
		//set whose elements are greater than or equal to fromElement
		System.out.println(ns.tailSet(400));//400 500 700 800 
		System.out.println(ns);

	}

}
