package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class MapEmployee {

	public static void main(String[] args) {
		Integer i = new Integer(10);
		Integer i1 = new Integer(10);
		System.out.println(i.hashCode());
		System.out.println(i1.hashCode());
		Map<Integer, String> inMap = new HashMap<>();
		inMap.put(i, "giri");
		inMap.put(i1, "giri1");
		System.out.println(inMap.size());

		// here allowing duplicate data to map object
		// I don't want to allow duplicate data to map object.
		// i want to make map size=1
		Employee e = new Employee(1200, "giri");
		Employee e1 = new Employee(1200, "giri");
		System.out.println(e.hashCode());
		System.out.println(e1.hashCode());
		System.out.println(e==e1);
		Map<Employee, String> emMap = new HashMap<>();
		emMap.put(e, "giri");
		emMap.put(e1, "giri1");
		System.out.println(emMap.size());

		
	}
}
