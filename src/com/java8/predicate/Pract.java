package com.java8.predicate;

import java.util.HashMap;
import java.util.Map;

public class Pract {

	public static void main(String[] args) {
		String s="welcome";

		char[] chars=s.toCharArray();
		
		Map<Character, Integer> map=new HashMap<Character, Integer>();
		for (char c : chars) {
			
			map.put(c, map.get(c)==null?1:map.get(c)+1);
		}
		
	}
	
}
