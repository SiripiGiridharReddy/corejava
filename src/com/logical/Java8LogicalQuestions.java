package com.logical;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.common.Employee;

public class Java8LogicalQuestions {

	public static void main(String[] args) {
		Integer intArray[]= {2,3,4,5,6,1,1,2,2,3,3,5,6,6,6,6,9,25,28,45};

		List<Integer> listOfNum = Arrays.asList(intArray);
		//get the duplicate numbers from array
		Set<Integer> s=new HashSet<>();
		Set<Integer> collect2 = listOfNum.stream().filter(n->!s.add(n)).collect(Collectors.toSet());
		collect2.forEach(c->System.out.println(c.intValue()));

		//get the duplicate repeated count using java 8. like 1--4,2--5
		Map<Integer, Integer> duMap = new HashMap<>();
		listOfNum.stream().forEach(ia->duMap.put(ia, duMap.get(ia)==null?1:duMap.get(ia)+1));
		duMap.entrySet().stream().filter(i->i.getValue()>1).forEach(entry->System.out.println(entry.getKey()+"--"+entry.getValue()));
		System.out.println(duMap);
		//sum of the numbers:
		int sum = listOfNum.stream().mapToInt(i->i).sum();
		System.out.println("sum of elements--"+sum);

		//Unique values from array
		List<Integer> collect = Arrays.stream(intArray).distinct().collect(Collectors.toList());
		collect.forEach(col->System.out.println(col));


		String str[]= {"giri","hari","giri","ram"};

		//get the unique string in the given array.
		List<String> asList = Arrays.asList(str);
		asList.stream().distinct().collect(Collectors.toList()).forEach(System.out::println);
		//find highest number
		Integer integer = listOfNum.stream().max(Integer::compare).get();
		System.out.println("highest num---"+integer);

		//second(n-th) highest number from array:
		Integer string = listOfNum.stream().sorted(Comparator.reverseOrder()).skip(3).findFirst().get();
		System.out.println("second higheest num---"+string);

		int even[]= {2,4,5,6,7,8};
		//ConvertInt to Integer
		Integer evenInteger[] = IntStream.of(even).boxed().toArray( Integer[]::new);
		//find the even number.
		Arrays.asList(evenInteger).stream().filter(ev->ev%2==0).collect(Collectors.toList()).forEach(a->System.out.println("even--"+a));

		//repeated chars in string o--4,a--3
		String str1 = "Javaa iss tooo good";
		List<Character> listOfChar = str1.chars().mapToObj(c->(char)c).collect(Collectors.toList());
		Map<Character, Integer> dumap=new HashMap<>();
		listOfChar.stream().filter(sp->sp!=' ').forEach(ia1->dumap.put(ia1, dumap.get(ia1)==null?1:dumap.get(ia1)+1));
		dumap.entrySet().stream().filter(i->i.getValue()>1).forEach(entry->System.out.println(entry.getKey()+"--"+entry.getValue()));

		//highest salary from employee. --skip(0) option when we do highest ,2nd highest then need to write skip.
		Employee employee = Employee.getEmployeeDetails().stream().sorted(Comparator.comparingDouble(Employee::getEmpSal).reversed()).skip(0).findFirst().get();

	}

}
