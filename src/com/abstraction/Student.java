package com.abstraction;

public class Student extends Employee {

	public Student(int empId, String empName) {
		super(empId, empName);
	}

	public static void main(String[] args) {

		
		Employee empl=new Student(12, "giri");
		
		
		System.out.println(empl.empId+","+empl.empName);
	}

}
