package com.collection.map;

public class Employee {
	private int sal;
	private String name;
	public Employee(int sal, String name) {
		this.sal = sal;
		this.name = name;
	}
	
	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employee [sal=" + sal + ", name=" + name + "]";
	}

}
