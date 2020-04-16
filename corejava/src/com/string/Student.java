package com.string;
class Employee
{
	String empName;
	int empNO;

	public Employee(String empName, int empNo)
	{
		this.empName = empName;
		this.empNO = empNo;
	}

	@Override
	public int hashCode()
	{
		final int prime = 31;
		int result = 1;
		result = prime * result + empNO;
		result = prime * result + ((empName == null) ? 0 : empName.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		if (empNO != other.empNO)
			return false;
		if (empName == null)
		{
			if (other.empName != null)
				return false;
		} else if (!empName.equals(other.empName))
			return false;
		return true;
	}
	
	
}


public class Student
{
	String stName;
	String stNo;

	
	
	public Student(String stName, String stNo)
	{
		super();
		this.stName = stName;
		this.stNo = stNo;
	}

	public static void main(String[] args)
	{
		Employee emp=new Employee("giri", 122);
		Employee emp1=new Employee("giri", 122);
		System.out.println(emp.hashCode());
		System.out.println(emp1.hashCode());
		
		System.out.println(emp.equals(emp1));
		
	}
}
