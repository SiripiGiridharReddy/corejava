package com.collections.list;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Teacher implements Comparable
{
	int stId;
	String stName;

	public Teacher(int stId, String stName)
	{
		super();
		this.stId = stId;
		this.stName = stName;
	}

	public int compareTo(Object o)
	{
		Teacher ss = (Teacher) o;
		if (stId == ss.stId)
			return 0;
		if (stId > ss.stId)
			return 1;
		else

			return -1;

	}
}

class Emp1 
{
	int empId;
	String empName;

	public Emp1(int empId, String empName)
	{
		this.empId = empId;
		this.empName = empName;
	}

}

public class SortedByArrayList
{

	public static void main(String[] args)
	{
		
	ArrayList<Teacher> al=new ArrayList<Teacher>();
	Teacher s=new Teacher(123, "giri");
	Teacher s1=new Teacher(321, "chenno");
	Teacher s2=new Teacher(222, "hyd");
	Teacher s3=new Teacher(44, "banglore");
	Teacher s4=new Teacher(44, "banglore");
	
	al.add(s);
	al.add(s1);
	al.add(s2);
	al.add(s3);
	al.add(s4);
	Collections.sort(al);
	System.out.println();
	Iterator<Teacher> tt=al.iterator();
	while(tt.hasNext())
	{
		Object o=tt.next();
		Teacher ts=(Teacher)o;
		System.out.println(ts.stId+",");
	}
	}
}
