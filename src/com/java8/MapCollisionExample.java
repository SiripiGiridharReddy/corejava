package com.java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MapCollisionExample {

	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) {
		Map<Customer, String> map=new HashMap<>();
		Customer customer = new Customer(12, "giri", "giri2230@gmail.com", Arrays.asList("112233","900019","8600997732"));
//		Customer customer1 = new Customer(12, "giri", "giri2230@gmail.com", Arrays.asList("112233","900019","8600997732"));
		Customer customer2 = new Customer(13, "hari", "hari2230@gmail.com", Arrays.asList("99799","90101230","98798"));
		Customer customer3 = new Customer(23, "Ramu", "RamNath@gmail.com", Arrays.asList("1123","6381678","95501234"));
		map.put(customer,"giri");
//		map.put(customer1,"giri");
		map.put(customer2,"hari");
		map.put(customer3,"ramu");
		
		String string = map.get(customer3);
		System.out.println(string);
		
		for (Map.Entry<Customer, String> cu : map.entrySet()) {
			Customer key = cu.getKey();
			
			System.out.println(key.getId()+",,"+key.getMail()+"--"+cu.getValue());
		}
		
	}
}
