package com.langfun;

//Naming conventions :
//class Names must starts with Capital Letters : Pascal case
// ex : EmployeeInfo
// ex : StudentDetails

//variables + methods must starts with small letters : Camel case
// ex :
// int studentId;
// String studentName;
// getStudentInfo(){}


public class TestIdentifiersDemo1 {
	
	int $studentRoll_Number;
	String _student_Name;

	public static void main(String[] args) {
		System.out.println("main method started ! ");
		
		TestIdentifiersDemo1 t1 = new TestIdentifiersDemo1 ();
		System.out.println(t1.$studentRoll_Number);
		System.out.println(t1._student_Name);
		t1.method1();
		
	}
	
	void method1()
	{
		System.out.println("method1 called ");
		
		
	}

}
// total 13 identifiers

