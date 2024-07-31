package com.abstraction;

public abstract class Employee {
	int empId;
	String empName;

	public Employee(int empId, String empName) {
		this.empId = empId;
		System.out.println("parent employee");
		this.empName = empName;
	}
}
