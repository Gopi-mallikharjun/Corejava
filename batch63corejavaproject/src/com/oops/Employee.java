package com.oops;

//POJO : Plain old Java Object
//DTO : Data Transfer Object
public class Employee {

	private int eid;
	private String firstname;
	private String lastname;
	private String uname;
	private String password;
	private int age;
	private double salary; 
	
	private long phone;
	
	public static final int COLLEGE_ID = 555;
	
	public void display() {
		System.out.println(eid);
		System.out.println(firstname);
		System.out.println(lastname);
		System.out.println(uname);
		System.out.println(password);
		System.out.println(age);
		System.out.println(salary);
		System.out.println(phone);
	}

	public Employee(int eid, String firstname, String lastname, String uname, String password, int age, double salary,
			long phone) {
		super();
		this.eid = eid;
		this.firstname = firstname;
		this.lastname = lastname;
		this.uname = uname;
		this.password = password;
		this.age = age;
		this.salary = salary;
		this.phone = phone;
	}

	
	
//	public void setEid(int eid) {
//		this.eid = eid;
//
//	}
//
//	public int getEid() {
//		return eid;
//	}
//
//	public void setFirstname(String firstname) {
//		this.firstname = firstname;
//	}
//
//	public String getFirstname() {
//		return firstname;
//	}
//	
//	public void setLastname(String lastname) {
//		this.lastname = lastname;
//	}
//	
//	public String getLastname(){
//		return lastname;
//	}
//	
//	public void setUsername(String uname) {
//		this.uname = uname + " Vcube";
//	}
//	
//	public String getUsername() {
//		return uname;
//	}
	
	//****************************
	
//	public int getEid() {
//		return eid;
//	}
//
//	public void setEid(int eid) {
//		this.eid = eid;
//	}
//
//	public String getFirstname() {
//		return firstname;
//	}
//
//	public void setFirstname(String firstname) {
//		this.firstname = firstname;
//	}
//
//	public String getLastname() {
//		return lastname;
//	}
//
//	public void setLastname(String lastname) {
//		this.lastname = lastname;
//	}
//
//	public String getUname() {
//		return uname;
//	}
//
//	public void setUname(String uname) {
//		this.uname = uname+ "Vcube" ;
//	}
//
//	public String getPassword() {
//		return password;
//	}
//
//	public void setPassword(String password) {
//		this.password = password;
//	}
//
//	public int getAge() {
//		return age;
//	}
//
//	public void setAge(int age) {
//		this.age = age;
//	}
//
//	public double getSalary() {
//		return salary;
//	}
//
//	public void setSalary(double salary) {
//		this.salary = salary;
//	}
//
//	public long getPhone() {
//		return phone;
//	}
//
//	public void setPhone(long phone) {
//		this.phone = phone;
//	}
//
//	public static int getCollegeId() {
//		return COLLEGE_ID;
//	}

	
	
}
