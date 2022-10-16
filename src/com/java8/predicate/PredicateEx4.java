package com.java8.predicate;

import java.util.List;
import java.util.function.Predicate;

import com.common.Employee;

public class PredicateEx4 {

	public static void main(String[] args) {
		
		Employee e=new Employee(1, "", 2);
		List<Employee> employeeDetails = e.getEmployeeDetails();
		
		Predicate<Employee> ep= a->a.getEmpSal()>5000;
		for (Employee employee : employeeDetails) {
			
			if(ep.test(employee)) {
				System.out.println(employee);
			}
		}
		
//		employeeDetails.stream().filter(e1->e1.getEmpSal()>4000).forEach(System.out::println);
		
	}
}
