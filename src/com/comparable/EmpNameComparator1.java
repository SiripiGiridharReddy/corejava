package com.comparable;

import java.util.Comparator;

import com.common.Employee;

public class EmpNameComparator1 implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		Employee empName=(Employee)o1;
		Employee empName2=(Employee)o2;
		return empName.getEmpName().compareTo(empName2.getEmpName());
	}

}
