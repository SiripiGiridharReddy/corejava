package com.array;
import java.util.ArrayList;
public class Array2
{
	public static void main(String[] args)
	{
		// before genaric format

		ArrayList al = new ArrayList();
		int ie=23;
		Integer iw=Integer.valueOf(ie);
		al.add(iw);
		
		al.add(12);
		al.add("hai");
		al.add("10");
		// in this al any type of data stored
		int i = (Integer) al.get(0);// no responce we must convert integer type
		System.out.println(i);// 12
		String str = (String) al.get(1);// we must convert into string type
		System.out.println(str);// hai

//		 ofter Genarics
		ArrayList<String> e = new ArrayList<String>();
		// e.add(10);//here only enter String type
		e.add("giri");
		e.add("dhar");
		e.add("Reddy");
		System.out.println(e);
		System.out.println(e.get(2));

	}

}
