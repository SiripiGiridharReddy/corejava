package com.java8.predicate;

import java.util.function.Predicate;

public class PredicateEx3 {

	public static void main(String[] args) {
		
		String[] st= {"giridahr","he","har","haritha","Ram","lakshma"};
		
		Predicate<String> s= a->a.length()>3;
		for (String string : st) {
			
			if(s.test(string)) {
				System.out.println(string);
			}
			
		}
		
		
	}
}
