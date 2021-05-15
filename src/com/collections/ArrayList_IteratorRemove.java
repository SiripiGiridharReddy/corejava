package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayList_IteratorRemove {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("giri");
		list.add("ram");
		list.add("naga");
		Iterator<String> s = list.iterator();
		
		while (s.hasNext()) {
			s.remove();
			String s1 = s.next();
			String s2 = s1.replaceAll("giri", "ramana");
			System.out.println(s1);

		}

	}

}
