package com.constructors;

public class Student {
	int sid;
	String sname;
	static int orgId;
	static String orgName;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize method called !");
	}

	public Student(int sid, String sname, int orgId, String orgName) {
		this.sid = sid;
		this.sname = sname;
		this.orgId = orgId;
		this.orgName = orgName;
	}

	Student() {

	}

	public static void main(String[] args) {
		Student s1 = new Student(1, "Jay", 1234, "Vcube");
		
		System.out.println(s1);

		s1 = new Student(2, "Shankar", 3456, "Vcube SS"); // Deep copy
		System.out.println(s1);

		s1.show();
		System.gc();

		// System.out.println(s1.equals(s1));

		Student s2 = new Student();
		System.out.println(s2);
		s2.show();
		// s2 = new Student();
		// System.out.println(s2);
		Student s3 = new Student();
		s3 = s2;
		System.out.println(s3);

	}

	void show() {
		System.out.println("*****************");
		System.out.println("Student ID : " + sid);
		System.out.println("Student name : " + sname);
		System.out.println("Student org ID : " + orgId);
		System.out.println("Student org Name : " + orgName);

	}

}
