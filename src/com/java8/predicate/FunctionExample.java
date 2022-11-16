package com.java8.predicate;

import java.util.function.Function;

public class FunctionExample {
	public static void main(String[] args) {

		Function<String, Integer> f=(x->x.length());
		Integer apply = f.apply("giridhar");

		System.out.println(apply);

	}
}
