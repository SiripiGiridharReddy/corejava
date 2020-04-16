package com.collections;
import java.util.HashSet;
import java.util.LinkedHashSet;


public class HashSetEx
{
public static void main(String[] args)
{
//	HashSet<Integer> s=new HashSet<Integer>();
	LinkedHashSet<Integer> s=new LinkedHashSet<Integer>();

	s.add(10);
	s.add(20);
	s.add(30);
	s.add(40);
	s.add(50);
	s.add(50);
	s.add(null);
	s.add(null);
	s.add(null);
	System.out.println(s);
	
}
}
