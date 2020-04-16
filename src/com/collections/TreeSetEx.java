package com.collections;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetEx
{
	public static void main(String[] args)
	{
		TreeSet t = new TreeSet();
		t.add("giri");
		t.add("chennai");
		// t.add(null); null is not allowd in TreeSet
		t.add("banglor");
		t.add("pune");
		t.add("pune");

		// System.out.println(t);//sorted by name because treeset implement
		// SortedSet
		Iterator<String> tt = t.iterator();
		while(tt.hasNext())
		{
			String ss=tt.next();
			System.out.println(ss);
		}
	}
}
