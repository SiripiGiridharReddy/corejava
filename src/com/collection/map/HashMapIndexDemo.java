package com.collection.map;

import java.util.HashMap;

public class HashMapIndexDemo {

	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();
		map.put("ABC", 100);

		String key = "ABC";
		int hashCode = key.hashCode();
		int hash = hashCode ^ (hashCode >>> 16);
		
		// Default initial capacity is 16
		int capacity = 16;
		int index = (capacity - 1) & hash;

		System.out.println("Key: " + key);
		System.out.println("HashCode: " + hashCode);
		System.out.println("Bucket Index: " + index);
		System.out.println("mapsize="+map.size());
	}

}
