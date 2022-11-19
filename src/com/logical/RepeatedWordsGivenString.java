package com.logical;
import java.util.ArrayList;

public class RepeatedWordsGivenString {

	public static void main(String[] args) {

		String s = "abababababaaa";

		ArrayList<String> list = new ArrayList<>();
		char[] charArray = s.toCharArray();


		boolean firstChar = false;
		
		for (char c : charArray) {
			if (c == 'b' || firstChar) {
				firstChar = true;
				if (c == 'a') {
					list.add(String.valueOf('b')+String.valueOf(c));
					firstChar = false;
				}
			}
		}
		System.out.println(list.get(0)+"--"+list.size());

	}

}
