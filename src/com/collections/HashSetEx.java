package com.collections;
import java.util.HashSet;
import java.util.LinkedHashSet;

import com.common.Employee;


public class HashSetEx
{
public static void main(String[] args)
{
//	HashSet<Integer> s=new HashSet<Integer>();
	
	LinkedHashSet<Employee> s=new LinkedHashSet<Employee>();

	
//	s.add(10);
//	s.add(20);
//	s.add(30);
//	s.add(40);
//	s.add(50);
//	s.add(50);
//	s.add(null);
//	s.add(null);
//	s.add(null);
	
	s.add(new Employee(10, "giri", 699));
	s.add(new Employee(10, "giri", 699));
	System.out.println(s.size());
	
}
}
