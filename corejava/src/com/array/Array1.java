package com.array;
import java.util.ArrayList;
import java.util.Iterator;

class Student
{
	String stname;
	int stno;

	public Student(String stname, int stno)
	{
		this.stname = stname;
		this.stno = stno;
	}
}

public class Array1
{

	public static void main(String[] args)
	{
		Student s = new Student("giri", 101);
		ArrayList list = new ArrayList();
		list.add(10);
		list.add(89.99);
		list.add("giri");
		list.add(s);
//		System.out.println(list);
		
		Iterator<Object> p=list.iterator();
		p.hasNext();
		{
	Object o=p.next();
	Integer s1=(Integer)o;
	System.out.println(s1);
	
		}
		
		
		
		/*for (Object o : list)
		{
			if (o instanceof Integer)
			{
				System.out.println(o.toString());
			} else if (o instanceof Teacher)
			{
				System.out.println(s.stname + "===" + s.stno);
			}

		}*/
//		ListIterator it1 = list.listIterator();
/*
		while (it.hasNext())
		{
			Object o = it.next();
			if (o instanceof Teacher)

			{
				Teacher ss = (Teacher) o;
				System.out.println(ss.stId);
			}
		}*/

	}
}
