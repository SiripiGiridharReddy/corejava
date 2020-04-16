package com.mapIteration;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapIterate {
	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<>();
		map.put("giri", 23);
		map.put("giri", 24);
		map.put("hari", 13);
		map.put("nare", 52);

		Integer i=map.get("giri");
		System.out.println(i);
		
		Set<Map.Entry<String, Integer>> entrysert = map.entrySet();
        Iterator<Map.Entry<String, Integer>> it=entrysert.iterator();
        
        while(it.hasNext())
        {
        	Entry<String, Integer> it1=it.next();
        	System.out.println(it1.getKey()+" "+it1.getValue());
        }
		
		
		
		
		
		
		
		
		
/*		Set<String> setStrin=map.keySet();
		Iterator<String> st=setStrin.iterator();
		while(st.hasNext())
		{
			String key=st.next();
			System.out.println(key);
		}
*/
		
	}
}
