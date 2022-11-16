package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SupplierExample {

	public static void main(String[] args) {
		
		Supplier<String> supplier= ()->"hello supplier";
		List<String> listOfString=Arrays.asList("giri","hari","ram");
		
		String orElseGet = listOfString.stream().filter(e->e.startsWith("kh")).findAny().orElseGet(supplier);
		System.out.println(orElseGet);
		
	}
}
