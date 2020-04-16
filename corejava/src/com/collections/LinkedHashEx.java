package com.collections;
import java.util.LinkedHashSet;


public class LinkedHashEx
{
public static void main(String[] args)
{
	LinkedHashSet<String> s=new LinkedHashSet<String>();
	s.add("giri");
	s.add("giri");
	s.add("giri");
	s.add("giri");
	s.add("giri");
	s.add("aa");
	s.add("vv");
	s.add("dd");
	s.add("dd");
	s.add(null);
	s.add(null);
	s.add(null);
	System.out.println(s);
	
}
}
