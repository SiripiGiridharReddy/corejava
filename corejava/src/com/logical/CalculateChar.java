package com.logical;
import java.util.HashMap;
import java.util.Map;

public class CalculateChar {
	public static void main(String[] args) {
		String str = "Giridaree";
		Map<Character, Integer> charMap = new HashMap<Character, Integer>();
	
		char[] arr = str.toCharArray();
		for (char value : arr) {
			
//			charMap.put(value,
//		                (charMap.get(value) == null ? 1 : (charMap.get(value) + 1)));
				if (charMap.containsKey(value)) {
					charMap.put(value, charMap.get(value)+1 );

				} else {
					charMap.put(value, 1);
				}
		}

		System.out.println(charMap);
	}
}
