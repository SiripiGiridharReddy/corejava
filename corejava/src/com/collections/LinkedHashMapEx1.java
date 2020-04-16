//package com.collections;
//import java.util.Collection;
//import java.util.Collections;
//import java.util.Iterator;
//import java.util.LinkedHashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Map.Entry;
//import java.util.Set;
//
//class Studen1 implements Comparable<Studen1>
//{
//	int stno;
//	String stname;
//
//	public Studen1(int stno, String stname)
//	{
//		super();
//		this.stno = stno;
//		this.stname = stname;
//	}
//public int compareTo(Studen1 o)
//{
//	if(stno==o.stno)
//	{
//		return 0;	
//	}
//	else if(stno>o.stno)
//	{
//		return 1;
//		
//	}
//	else 
//		return -1;
//}
//
//}
//
//class Employee
//{
//	int empno;
//	String empName;
//
//	public Employee(int empno, String empName)
//	{
//		super();
//		this.empno = empno;
//		this.empName = empName;
//	}
//
//}
//
//public class LinkedHashMapEx1
//{
//	public static void main(String[] args)
//	{
//		LinkedHashMap<Studen1, Employee> lh = new LinkedHashMap<Studen1, Employee>();
//		Studen1 n = new Studen1(55, "chennai");
//		Employee e = new Employee(98, "htc");
//		lh.put(new Studen1(10, "giri"), new Employee(1, "giridharRedddy"));
//		lh.put(new Studen1(20, "arun"), new Employee(5, "arunRedddy"));
//		lh.put(new Studen1(50, "welcome"), new Employee(6, "welcoemRedddy"));
//		lh.put(n, e);
//
//		Collections.sort((List<Studen1>) lh);
//		Set<Entry<Studen1, Employee>> ee=lh.entrySet();
//		Iterator hh=ee.iterator();
//				while(hh.hasNext())
//				{
//					Object o=hh.next();
//					Map.Entry<Studen1, Employee> kk=(Map.Entry<Studen1, Employee>)o;
//					Studen1 studen1=kk.getKey();
//					Employee employee=kk.getValue();
//					System.out.println(studen1.stno+"+"+studen1.stname+"=="+employee.empno+"+"+employee.empName);
//				}
//	}
//}
