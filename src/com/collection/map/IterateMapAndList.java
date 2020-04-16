 package com.collection.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class IterateMapAndList {
	public static void main(String[] args) {
		List<Map<String, Object>> list = new ArrayList<>();
		Map<String, Object> map1 = new HashMap<>();
		Employee emp = new Employee(67, "giri");
		Employee emp1 = new Employee(23, "hariw");
		map1.put("giri", emp);
		map1.put("raju", emp1);
		list.add(map1);
		Iterator<Map<String, Object>> it = list.iterator();
		while (it.hasNext()) {
			Map<String, Object> mp = it.next();
			Set<Map.Entry<String, Object>> mpentery = mp.entrySet();
			Iterator<Entry<String, Object>> itmap = mpentery.iterator();
			while (itmap.hasNext()) {
				Entry<String, Object> m1 = itmap.next();
				System.out.println(m1.getKey());
				Employee rr = (Employee) m1.getValue();
				System.out.println(rr.getName() + " " + rr.getSal() + m1.getValue());
			}
		}

	}

}
