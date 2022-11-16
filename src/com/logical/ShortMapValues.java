package com.logical;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import com.common.Employee;


public class ShortMapValues {

	public static void main(String[] args) {
	
		Map<Employee, String> em=new HashMap<Employee, String>();
		Employee emp2=new Employee(66, "giri", 1290);
		Employee emp=new Employee(11, "hari", 4990);
		Employee emp1=new Employee(44, "balu", 7677);
		Employee emp3=new Employee(13, "Ram", 5455);
		Employee emp4=new Employee(54, "OM", 656753);
		em.put(emp, "h");
		em.put(emp2, "h");
		em.put(emp3, "h");
		em.put(emp4, "h");
		
//		em.values().stream().flatMap(e->e.)
	em.keySet().stream().map(e->e.getEmpSal()).sorted();
	}
}
