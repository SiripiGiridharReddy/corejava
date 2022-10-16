package com.java8.predicate;

import java.util.Arrays;
import java.util.List;

public class PredicateEx5 {

	 public static void main(String[] args) {
		
		 List<Integer> l= Arrays.asList(4,2,3,1,2,4);
//		 l.stream().filter(a->a>2).map(i->i*2).forEach(System.out::println);
		 l.stream().filter(a->a>2).map(i->i*2).forEach(System.out::println);
	}
}
