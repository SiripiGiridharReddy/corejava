package com.logical;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DuplicateOrUniqueWordFromGivenArray {

	public static void main(String[] args) {
		String [] strArray={"kolkata", "delhi", "pune", "mumbai"};

		Map<Character,Integer> map=new HashMap<>();
		for(String string:strArray) {
			char[] chars = string.toCharArray();
			map.clear();
			for (char ch : chars) {
				map.put(ch, map.get(ch)==null?1:map.get(ch)+1);
			}
			Set<Character> setOfChar=map.keySet();
			boolean duplicate=false;
			for (char ch : setOfChar) {
				if(map.get(ch)>1) {
					duplicate=true;
				}
			}
			if(!duplicate) {
				System.out.println(string);
			}
		}
	}
}
