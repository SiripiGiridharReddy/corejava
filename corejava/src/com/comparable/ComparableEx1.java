package com.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Employee implements Comparable<Employee> {

	int empId;
	String empName;

	public Employee(int empId, String empName) {
		this.empId = empId;
		this.empName = empName;
	}

@Override
	public int compareTo(Employee emp) {

		if (empId == emp.empId)
			return 0;
		else if (empId > emp.empId)
			return 1;
		else
			return -1;
	}
//
//	public int compareTo(Employee emp) {
//		
//		return empName.compareTo(emp.empName);
//	}
	
}

public class ComparableEx1 {
	public static void main(String[] args) {
		List<Employee> employeeList=new ArrayList<>();
		employeeList.add(new Employee(1255, "giri"));
		employeeList.add(new Employee(15, "kji"));
		employeeList.add(new Employee(695, "raju"));
		
		Collections.sort(employeeList);
		Iterator<Employee> employeeItrator=employeeList.iterator();
		while (employeeItrator.hasNext()) {
			Employee employee3 = (Employee) employeeItrator.next();
			System.out.println(employee3.empId+"  "+employee3.empName);
			
		}
		
	}
}
