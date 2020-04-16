package com.collections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ArrayListRemoveDuplicate
{
public static void main(String[] args)
{
		ArrayList<String> list = new ArrayList<>();
		list.add("giri");
		list.add("giri");
		list.add("hai");
		list.add("giri");
		list.add("chennai");
		System.out.println(list.size());
		System.out.println("with duplications:"+list);
		Set<String> ss=new HashSet<String>();
		ss.addAll(list);
		
		System.out.println("Rns:"+ss);
		
		ArrayList al=new ArrayList(ss);
	System.out.println(al);
}
}
