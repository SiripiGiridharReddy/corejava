package com.java8.mapflatmap;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//youtube video.
//https://www.youtube.com/watch?v=TM6TZvVoAko
public class Main {

	public static void main(String[] args) {

		List<String> citiesWorkedIn1=new ArrayList<String>();
		citiesWorkedIn1.add("Bangalore");
		citiesWorkedIn1.add("Pune");
		Employee e1=new Employee(1, "Giri", citiesWorkedIn1);

		List<String> citiesWorkedIn2=new ArrayList<String>();
		citiesWorkedIn2.add("Bangalore");
		citiesWorkedIn2.add("Pune");
		citiesWorkedIn2.add("Nagpur");
		citiesWorkedIn2.add("Hyderabad");

		Employee e2=new Employee(2, "Ram", citiesWorkedIn2);
		List<String> citiesWorkedIn3=new ArrayList<String>();
		citiesWorkedIn3.add("Bangalore");
		citiesWorkedIn3.add("Pune");
		citiesWorkedIn3.add("Nagpur");
		citiesWorkedIn3.add("Hyderabad");
		citiesWorkedIn3.add("Chennai");
		citiesWorkedIn3.add("Noida");
		Employee e3=new Employee(3, "SriRam", citiesWorkedIn3);

		List<Employee> listOfEmp=new ArrayList<>();
		listOfEmp.add(e1);
		listOfEmp.add(e2);
		listOfEmp.add(e3);
		System.out.println(listOfEmp);

		//		This is in java 7
		//		List<Integer> listOfIds=new ArrayList<>();
		//
		//		for (Employee employee : listOfEmp) {
		//			listOfIds.add(employee.getId());
		//		}
		//        System.out.println("listofIds=="+listOfIds);

		//		This is in java 8 using map function.

		List<Integer> listOfInteger = listOfEmp.stream().map(emp->emp.getId()).collect(Collectors.toList());
		System.out.println(listOfInteger);
		//when we use map we will get duplicates. to avoid that we need to use flatmap
		List<List<String>> collect = listOfEmp.stream().map(emp->emp.getCitiesWorkedIn()).collect(Collectors.toList());
		System.out.println(collect);
		//output: [[Bangalore, Pune], [Bangalore, Pune, Nagpur, Hyderabad], [Bangalore, Pune, Nagpur, Hyderabad, Chennai, Noida]]
		Set<String> collect2 = listOfEmp.stream().flatMap(emp->emp.getCitiesWorkedIn().stream()).collect(Collectors.toSet());
		System.out.println(collect2);
		//output: [Chennai, Nagpur, Pune, Noida, Hyderabad, Bangalore]

	}

}
