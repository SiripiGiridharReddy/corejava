package com.collections;
import java.util.LinkedList;

public class LinkedLi
{
	public static void main(String[] args)
	{

		LinkedList<String> list = new LinkedList<String>();
		list.add("giri");
		list.add("chenni");
		list.add("aruna");
		list.add("hyd");
		list.add("banglore");
		System.out.println(list);
		list.add(1, "welcome");
		System.out.println(list);
		list.addFirst("A");
		System.out.println(list);
		list.addLast("B");
		System.out.println(list);
		LinkedList<String> list1 = new LinkedList<String>();
		list1.add("giri");
		list1.add("chenni");
		list1.add("aruna");
		list1.add("hyd");
		list1.add("banglore");
		list1.addAll(list);
		for(String s:list1)
		{
			System.out.println(s);
		}
	}
}
