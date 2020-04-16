package com.functionalinterface;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class PersonMain {

	public static void main(String[] args) {
		List<Person> listOfPerson = new LinkedList<>();
		/*Person p1 = new Person("giri", "reddy", 26);
		Person p2 = new Person("balaji", "reddy", 28);
		Person p3 = new Person("subramanyam", "reddy", 25);
		listOfPerson.add(p1);
		listOfPerson.add(p2);
		listOfPerson.add(p3);
		
		Collections.sort(listOfPerson, (q1, q2) -> {return p1.getAge() - p2.getAge();});
		System.out.println("the results");
		*/
		
		listOfPerson.add(new Person("giri", "reddy", 26));
		listOfPerson.add(new Person("balaji", "reddy", 28));
		listOfPerson.add(new Person("subramanyam", "reddy", 25));

		Collections.sort(listOfPerson, ( q1, q2) -> {return q1.getAge() - q2.getAge();});
		System.out.println("the results");
		for (Person person : listOfPerson) {
			System.out.println(person.getFirstName() + "" + person.getLastName() + "" + person.getAge());
		}
		
		Collections.sort(listOfPerson,(n1,n2)->{return n1.getFirstName().compareTo(n2.getFirstName());});

		System.out.println("sorting by names=============");
		for(Person sortByName:listOfPerson)
		{
			
			System.out.println(sortByName.getFirstName() + "" + sortByName.getLastName() + "" + sortByName.getAge());
		}
		
		
	}

}
