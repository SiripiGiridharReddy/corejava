package com.immutable;

public class ImmutableMain {
	public static void main(String[] args) {
		Address address = new Address(988, "smp");
		Address address1 = new Address(22, "mmp");

		Employee e = new Employee(12, "giri", address);
		Address a1 = e.getAddr();
		System.out.println(a1.getHsNo() + "" + a1.getVillage());
		System.out.println(e.getEmpId());
		Employee e1 = new Employee(13, "ram", address1);
		System.out.println(e1.getEmpId());

	}
}
