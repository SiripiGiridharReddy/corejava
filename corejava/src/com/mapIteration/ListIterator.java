package com.mapIteration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

class Employee {
	int id;
	String name;

	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}

public class ListIterator {
	public static void main(String[] args) {

		List<Map<Object, String>> list = new ArrayList<>();
		Employee emp = new Employee(12, "giri");
		Employee emp1 = new Employee(13, "sure");
		Map<Object, String> map = new HashMap<>();
		map.put(emp, "firstempl");
		map.put(emp1, "seconempl");
		list.add(map);
		Iterator<Map<Object, String>> iter = list.iterator();
		while (iter.hasNext()) {
			Map<Object, String> iteraemap = iter.next();
			Set<Map.Entry<Object, String>> mapentery = iteraemap.entrySet();
			Iterator<Entry<Object, String>> iteratoryentery = mapentery.iterator();
			while (iteratoryentery.hasNext()) {
				Entry<Object, String> entry = iteratoryentery.next();
				Object o = entry.getKey();
				Employee e = (Employee) o;
				System.out.println(e.id + e.name + "  " + entry.getValue());

			}

		}

	}
}
