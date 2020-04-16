package com.array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Studen6 implements Comparable
{
	int stid;
	String stname;

	public Studen6(int stid, String stname)
	{
		super();
		this.stid = stid;
		this.stname = stname;
	}

	@Override
	public int compareTo(Object o)
	{
		Studen6 s3 = (Studen6) o;
		if (stid<s3.stid)
			return -1;
		return stid;
			}
}

public class Array5
{
	public static void main(String[] args)
	{
		ArrayList al = new ArrayList();
		Studen6 s = new Studen6(10, "jjj");//s3=10, stid=
		Studen6 s1 = new Studen6(2, "oo");
		Studen6 s2 = new Studen6(5, "ii");
		Studen6 s7 = new Studen6(898, "ii");
		
		al.add(s);
		al.add(s1);
		al.add(s2);
		al.add(s7);
		
		
		
		Collections.sort(al);
		Iterator<Studen6> su=al.iterator();
		
		while(su.hasNext())
		{
		Studen6 so=	su.next();
		System.out.println(so.stid+"=="+so.stname);
		}
		

	}
}
