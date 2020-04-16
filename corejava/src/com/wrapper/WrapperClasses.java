package com.wrapper;

class Employee {
	String empName;

}

public class WrapperClasses {

	public static void main(String[] args) {

		Employee employee = new Employee();
		Object o = new Object();
		Employee emp = (Employee) o;

		// System.out.println(employee.hashCode());
		String s = "122";
		int i = Integer.parseInt(s);
		System.out.println(i);

		Integer in = new Integer(98);
		System.out.println(in.hashCode());

	}

}
