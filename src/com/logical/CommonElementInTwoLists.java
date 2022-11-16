package com.logical;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonElementInTwoLists {
	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
		List<Integer> list2 = new ArrayList<>(Arrays.asList(1, 2, 3));
		List<Integer> collect = list1.stream().distinct().filter(list2::contains).collect(Collectors.toList());
		System.out.println(collect);
	}
}
