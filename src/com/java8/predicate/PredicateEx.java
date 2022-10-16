package com.java8.predicate;

import java.util.function.Predicate;

public class PredicateEx {

	public static void main(String[] args) {
		
		Predicate<Integer> pr=i->i%2==0;
		System.out.println(pr.test(2));
		System.out.println(pr.test(3));
		
	}
}
