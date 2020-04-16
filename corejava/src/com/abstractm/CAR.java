package com.abstractm;

abstract class Vehicle {
	String s;

	public Vehicle(String s) {
		this.s = s;
	}

	public abstract void m1();
	public void m2() {
		System.out.println("m2() --vehicle class");
	}
	
}

abstract class Bike extends Vehicle {
	public Bike(String s) {
		super(s);

	}
	public void m1() {
		System.out.println("implement m1() --in Bike class");
	}
	public void bike() {
		System.out.println("bike() inside abstract method");
	}
}

public class CAR extends Bike implements Vehical {

	public CAR(String s) {
		super(s);
		// TODO Auto-generated constructor stub
	}
	public void m1() {
		System.out.println("implement m1() --in car class");
	}

	public static void main(String[] args) {

		Vehicle Vehicle = new CAR("car constructor");
		Vehicle.m1();
		Vehicle.m2();
	}

}
