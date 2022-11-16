package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.common.Employee;
class Customer{
	
	int id;
	String name;
	String mail;
	List<String> phoneNumber;
	
	
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
//		result = prime * result + id;
//		result = prime * result + ((mail == null) ? 0 : mail.hashCode());
//		result = prime * result + ((name == null) ? 0 : name.hashCode());
//		result = prime * result + ((phoneNumber == null) ? 0 : phoneNumber.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		if (id != other.id)
			return false;
		if (mail == null) {
			if (other.mail != null)
				return false;
		} else if (!mail.equals(other.mail))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (phoneNumber == null) {
			if (other.phoneNumber != null)
				return false;
		} else if (!phoneNumber.equals(other.phoneNumber))
			return false;
		return true;
	}
	public Customer(int id, String name, String mail, List<String> phoneNumber) {
		super();
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.phoneNumber = phoneNumber;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public List<String> getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(List<String> phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	
	public static List<Customer> getAllCustomer(){
		
		return Stream.of(
				new Customer(12, "giri", "giri2230@gmail.com", Arrays.asList("112233","900019","8600997732")),
				new Customer(13, "hari", "hari2230@gmail.com", Arrays.asList("99799","90101230","98798")),
				new Customer(23, "Ramu", "RamNath@gmail.com", Arrays.asList("1123","6381678","95501234"))
				).collect(Collectors.toList());
	}
}
public class MapFlatMapExample {
	public static void main(String[] args) {

//		Map  map()method used for transformation
//		<R> Stream<R> map(Function<? super T,? extends R> mapper)
//	flatmap() is used for transformation + flattering
		// Creating a list of Integers
		List<String> list = Arrays.asList("geeks", "gfg", "g", "e", "e", "k", "s");
//		list.stream().map(String::toUpperCase).forEach(System.out::println);

		//mapping will be done one to one And ONly mapping
		//2 Conditions at a time
		List<Customer> allCustomer = Customer.getAllCustomer();
		List<String> collect = allCustomer.stream().map(c->c.getMail()).map(String::toUpperCase).filter(c->c.equals("GIRI2230@GMAIL.COM")).collect(Collectors.toList());
		System.out.println(collect);
		//write 2 conditions in a filter
		//Normal map function
		List<List<String>> collect2 = allCustomer.stream().map(cu->cu.getPhoneNumber()).collect(Collectors.toList());
		System.out.println(collect2);
		//Using flatMap
		 List<String> collect3 = allCustomer.stream().flatMap(cu->cu.getPhoneNumber().stream()).collect(Collectors.toList());
		System.out.println(collect3);

		//More than 2 condition using filter
		
		allCustomer.stream().filter(c->c.getName().equals("giri")&&c.getMail().equals("giri2230@gmail.com")).map(c->c.getName()).forEach(System.out::println);
		
	}
}
