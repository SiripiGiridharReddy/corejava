package com.immutable;

public final class Employee {
	private int empId;
	private String empName;
	private Address addr;

	public Employee(int empId, String empName, Address addr) {
		this.empId = empId;
		this.empName = empName;
		this.addr = addr;
	}

	public int getEmpId() {
		return empId;
	}

	public String getEmpName() {
		return empName;
	}

	public Address getAddr() {
		return addr;
	}

	public static void main(String[] args) {
		
		Address add = new Address(987, "");
		Employee emp = new Employee(11, "fd", add);

	}
}
