package com.mapIteration;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapIterator2 {
	public static void main(String[] args) {

		Map<Map<String, String>, String> m = new HashMap<>();
		Map<String, String> internalMap = new HashMap<>();
		internalMap.put("onion", "this is oni");
		internalMap.put("potato", "this is opotato");
		m.put(internalMap, "fruits");
		m.put(internalMap, "fruit");

		Set<Map.Entry<Map<String, String>, String>> it = m.entrySet();
		Iterator<Entry<Map<String, String>, String>> it1 = it.iterator();
		while (it1.hasNext()) {
			Entry<Map<String, String>, String> iter = it1.next();
			System.out.println(iter.getValue() + "" + iter.getKey());
			Map<String, String> map = iter.getKey();
		
			Set<Map.Entry<String, String>> my = map.entrySet();
			Iterator<Entry<String, String>> it2 = my.iterator();
			while (it2.hasNext()) {
				Entry<String, String> entry = it2.next();
				System.out.println(entry.getKey() + "" + entry.getValue());
			}

		}

	}
}
