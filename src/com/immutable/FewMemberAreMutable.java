package com.immutable;

import com.compositionAggregation.Address;

public final class FewMemberAreMutable {

	private final String firstName;
	private final String lastName;
	private final Address1 address;

	public FewMemberAreMutable(String firstName, String lastName, Address1 address) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public Address1 getAddress() {
		return address;
	}

public static void main(String[] args) {
	Address1 ad1=new Address1("tirupati", "517501");
	FewMemberAreMutable fn=new FewMemberAreMutable("giri", "reddy", ad1);
	
	System.out.println(fn.getAddress().county+":"+fn.getAddress().zip);
	//get the address obj, and setting values
	Address1 address2 = fn.getAddress();
	address2.setCounty("51569");
	address2.setCounty("smp");
	
	//modifying  immutable object by using setter method in address class..
	System.out.println(fn.getAddress().county+":"+fn.getAddress().zip);
}
}
