package com.methodreference;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class PersonMain {

	public static void main(String[] args) {
		List<Person> listOfPerson = new LinkedList<>();
		listOfPerson.add(new Person("giri", "reddy", 26));
		listOfPerson.add(new Person("balaji", "jjj", 28));
		listOfPerson.add(new Person("subramanyam", "reddy", 25));

		/*Collections.sort(listOfPerson, ( q1, q2) -> {return q1.getAge() - q2.getAge();});
		System.out.println("the results");
		for (Person person : listOfPerson) {
			System.out.println(person.getFirstName() + "" + person.getLastName() + "" + person.getAge());
		}
		
Collections.sort(listOfPerson,(n1,n2)->{return n1.getFirstName().compareTo(n2.getFirstName());});
*/		
		System.out.println("method references");
		Collections.sort(listOfPerson ,Person::compareTo);
		System.out.println(listOfPerson);
		System.out.println("method references2");
		
		listOfPerson.forEach(System.out::println);

		/*System.out.println("sorting by names=============");
		for(Person sortByName:listOfPerson)
		{
			
			System.out.println(sortByName.getFirstName() + "" + sortByName.getLastName() + "" + sortByName.getAge());
		}*/
		
		
	}

}
