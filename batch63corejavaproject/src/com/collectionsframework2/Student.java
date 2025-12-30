package com.collectionsframework2;

public class Student implements Comparable<Student> {
	int sid;
	String sname;
	double marks;
	int age;

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", marks=" + marks + ", age=" + age + "]";
	}

	public Student(int sid, String sname, double marks, int age) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.marks = marks;
		this.age = age;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public int compareTo(Student o) {
		if (this.getSid() < o.getSid()) {
			return -1;
		} else if (this.getSid() > o.getSid()) {
			return 1;
		} else {
			return 0;
		}

//		return this.getSname().compareTo(o.getSname());

	}

}
