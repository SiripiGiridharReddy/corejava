package com.logical;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import com.common.Employee;

public class Java8Employee {

	public static void main(String[] args) {
		List<Employee> employeeDetails = Employee.getEmployeeDetails();
		
//		Employee employee = employeeDetails.stream().sorted(Comparator.comparingDouble(Employee::getEmpSal).reversed()).skip(0).findFirst().get();
		
		String ss="java is too good";
		String[] split = ss.split(" ");
		
		Arrays.sort(split);
		
		for(String a:split) {
			
			System.out.println(a);
		}
//		System.out.println(split.toString());
		
	}
}
