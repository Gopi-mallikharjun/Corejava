package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

// ArrrayList default capacity is 10 --> When we added 11th element the capacity will be 15
// Internally it's following the formula is --> ((old capacity) *3)/2 --> 15 is 22.5
public class TestListDemo13 {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>();// 10 //ArrayList,Vector,Stack // LinkedList

		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(60);
		l.add(null);
		l.add(null);
		
//		l.add(70);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);
//		l.add(80);

		System.out.println(l);

		System.out.println(l.size());

//		List<Integer>l1 = l.subList(0, 4);
//		System.out.println(l1);

	}

}
