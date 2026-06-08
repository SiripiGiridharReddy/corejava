package com.collection.map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentEx {

	public static void main(String[] args) {

		Map<String, Integer> map=new ConcurrentHashMap();
//		Map<String, Integer> map=new HashMap();
		map.put("One", 1);
		map.put("Two", 2);
		map.put("Three", 3);

		Iterator<Entry<String, Integer>> iterator = map.entrySet().iterator();

		while(iterator.hasNext()) {
			Entry<String, Integer> entry = iterator.next();
			if(entry.getKey().equals("Two")) {
				map.put("Four", 4);//This is called fail first when you use hashMap.-
			}
		}

		System.out.println(map);

	}
}
