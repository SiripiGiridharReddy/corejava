package com.collections;
import java.util.LinkedHashSet;

public class LinkedHashSetEx
{
	public static void main(String[] args)
	{
		LinkedHashSet<Integer> s = new LinkedHashSet<Integer>();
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
