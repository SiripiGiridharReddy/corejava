package com.common;

import java.util.ArrayList;
import java.util.List;

public class Employee {

	private int empId;
	private String empName;
	private int empSal;
	
	public Employee(int empId, String empName, int empSal) {
		this.empId = empId;
		this.empName = empName;
		this.empSal = empSal;
	}
//	public Employee(int empId2, String empName2, int empSal2) {
//		this.empId = empId2;
//		this.empName = empName2;
//		this.empSal = empSal2;
//	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getEmpSal() {
		return empSal;
	}
	public void setEmpSal(int empSal) {
		this.empSal = empSal;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSal=" + empSal + "]";
	}
	//equals and hash code::
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + empId;
		result = prime * result + ((empName == null) ? 0 : empName.hashCode());
		long temp;
		temp = Double.doubleToLongBits(empSal);
		result = prime * result + (int) (temp ^ (temp >>> 32));
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		if (empId != other.empId)
			return false;
		if (empName == null) {
			if (other.empName != null)
				return false;
		} else if (!empName.equals(other.empName))
			return false;
		if (Double.doubleToLongBits(empSal) != Double.doubleToLongBits(other.empSal))
			return false;
		return true;
	}
	

	public static List<Employee> getEmployeeDetails(){
		List<Employee> l=new ArrayList<Employee>();
		Employee emp2=new Employee(66, "giri", 1290);
		Employee emp=new Employee(11, "hari", 4990);
		Employee emp1=new Employee(44, "balu", 7677);
		Employee emp3=new Employee(13, "Ram", 5455);
		Employee emp4=new Employee(54, "OM", 656753);
		l.add(emp);
		l.add(emp1);
		l.add(emp2);
		l.add(emp3);
		l.add(emp4);
		return l;
	}
	
}
