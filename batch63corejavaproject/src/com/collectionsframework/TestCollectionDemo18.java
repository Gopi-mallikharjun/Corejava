package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

//HashSet internally working based on HashMap,
//Where HashMap is working based on Hashtable and in HashMap the values are representing 
// in the form of Key and Value pairs, Where key cannot be duplicated but values can be  duplicate.


public class TestCollectionDemo18 {

	public static void main(String[] args) { 
       System.out.println("Main method started !!");
		Set<Integer> s = new HashSet<>();//LinkedHashSet
		s.add(10);//10 --> 16)10(0 --> 10
		s.add(18);//2 --> 16)18(1 --> 2+
		
		s.add(32);//0 --> 16)32(2 --> 0
		s.add(46);//14 --> 16)46(2 --> 14
		s.add(52);//4 --> 16)52(3 --> 4
		s.add(60);//8 --> 16)60(3 --> 12
		System.out.println(s);// 32 18 52 10 60 46 
		
		System.out.println("Main method ended !!");
		
		
	}

}
