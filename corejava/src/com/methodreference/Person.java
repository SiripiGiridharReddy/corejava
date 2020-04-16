package com.methodreference;

import java.util.Comparator;

public class Person implements Comparable<Person> {

	private String firstName,lastName;
	private int age;
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Person(String firstName, String lastName, int age) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Person [firstName=" + firstName + ", lastName=" + lastName + ", age=" + age + "]";
	}
	
	/*@Override
	public int compare(Person o1, Person o2) {
		return o1.getFirstName().compareTo(o2.firstName);
	}*/
	@Override
	public int compareTo(Person o) {
		// TODO Auto-generated method stub
		return this.firstName.compareTo(o.firstName);
	}
}
