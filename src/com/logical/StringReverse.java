package com.logical;

public class StringReverse {
	public static void main(String[] args) {
		// Using treditonal approach
		String string1 = "";
		System.out.println(string1.length());

		String string = "Girii";
		String result = "";
		for (int i = string.length() - 1; i >= 0; i--) {
			result = result + string.charAt(i);
		}
		System.out.println(result);

	}
}
