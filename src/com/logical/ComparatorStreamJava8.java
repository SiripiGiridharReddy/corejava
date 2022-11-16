package com.logical;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.common.Employee;

public class ComparatorStreamJava8 {
public static void main(String[] args) {
	Employee e=new Employee(1, "", 900);
	List<Employee> employeeDetails = e.getEmployeeDetails();
	
	//filter
	List<Employee> collect = employeeDetails.stream().filter(emp->emp.getEmpName().startsWith("g")).collect(Collectors.toList());
	collect.forEach(coll->System.out.println(coll));
	employeeDetails.sort(Comparator.comparing(Employee::getEmpSal).thenComparing(Employee::getEmpName));
//	employeeDetails.sort(Comparable.com);
	
	//print the employee details using foreach in java 8
	employeeDetails.forEach(e1->System.out.println(e1));
}
	
}
