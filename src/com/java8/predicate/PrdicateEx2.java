package com.java8.predicate;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.common.Employee;

public class PrdicateEx2 {
	public static void main(String[] args) {
		Employee ep = new Employee(90, "", 9);
		List<Employee> el=ep.getEmployeeDetails();

		List<Employee> collect = el.stream().filter(s->s.getEmpSal()>4000&&s.getEmpName().equalsIgnoreCase("hari")).collect(Collectors.toList());
		List<Integer> collect1=el.stream().map(
				e->e.getEmpId()
				).filter(e->e>3).collect(Collectors.toList());
		System.out.println(collect1);
		Predicate<Employee> empPr=sal->sal.getEmpSal()>100;
		System.out.println(empPr.test(ep));
	}
}
