package com.logical;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindDuplicateCharactor {
	public static void main(String[] args) {

		String s = "giridharr";
		Map<Character, Integer> map = new HashMap();
		char[] arraych = s.toCharArray();
		for (char ch : arraych) {
			map.put(ch, map.get(ch) == null ? 1 : map.get(ch) + 1);
		}
		System.out.println(map);
		Set<Character> che = map.keySet();
		for (char ch : che) {
			if (map.get(ch) > 1) {
				System.out.println(ch + "=" + map.get(ch));
			}
		}
	}
}
