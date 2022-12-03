package com.logical;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaxRepeatedCharInString {

	static String testcase1 = "Hello! Are you all fifne? What are u doiiiiiiiiiiiiiiiiiing today? Hey Guyz,Listen! I have a plan for today.";

	public static void main(String[] args) {
		MaxRepeatedCharInString test = new MaxRepeatedCharInString();
		List<Character> result = test.maximumOccurringChars(testcase1, true);
		System.out.println(result);
	}
	public List<Character> maximumOccurringChars(String str, Boolean skipSpaces) {
		Map<Character, Integer> map = new HashMap<>();
		List<Character> occurrences = new ArrayList<>();
		int maxOccurring = 0;

		char[] charArray = str.toCharArray();
		for (char c : charArray) {
			if (skipSpaces && c == ' ')      // skips spaces if needed
				continue;
			map.put(c, map.get(c)==null?1:map.get(c)+1);

			if (map.get(c) > maxOccurring) {
				maxOccurring = map.get(c);         // saves max occurring
			}
		}

		// finds all characters with maxOccurring and adds it to occurrences List
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == maxOccurring) {
				occurrences.add(entry.getKey());
			}
		}

		return occurrences;
	}

}
