package com.hcl.atma.accentr;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class MapValDuplicateRemove {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Vivaldi", "Antonio");
		map.put("Belucci", "Monica");
		map.put("Gudini", "giri");
		map.put("Verdo", "giri");
		map.put("Maracci", "giri");
		map.put("Carleone", "Vito");
		map.put("Bracco", "Luka");
		map.put("Stradivari", "Antonio");

		System.out.println("Iterate Map objects");
		
		for (Map.Entry<String, String> st : map.entrySet()) {
			
			System.out.println(st.getKey()+","+st.getValue());
		}
		
		System.out.println("Before"+map);
		
		
		Set<String> setVal = new HashSet<>();
		
		 map=map.entrySet()
		    .stream()
		    .filter(entry -> setVal.add(entry.getValue()))
		    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.printf("After: %s%n", map);    
	}
}
