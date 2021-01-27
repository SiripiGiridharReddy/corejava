package com.collection.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;


public class MapExample {
	public static void main(String[] args) {
		Map<Object, String> map = new HashMap<>();
		System.out.println(map.hashCode());
		Employee e1=new Employee(23, "Giri");
		Employee e2=new Employee(23, "Giri");
		Employee e3=new Employee(23, "Giri");
		map.put( e1,"1");
		map.put( e2,"1");
		map.put( e3,"1");
		
		for(Entry<Object, String> map1:map.entrySet())
		{
			map1.getKey();
			System.out.println(map1.getKey().toString());
		}
	}
}
