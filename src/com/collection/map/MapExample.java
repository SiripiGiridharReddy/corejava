package com.collection.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;


public class MapExample {
	public static void main(String[] args) {
		Map<String, Object> map = new HashMap<>();
		System.out.println(map.hashCode());
		map.put("biri",  new Employee(67, "giri"));
		map.put("balu",  new Employee(69,"markonda"));
		for(Entry<String, Object> map1:map.entrySet())
		{
			map1.getKey();
			System.out.println(map1.getValue().toString());
		}
	}
}
