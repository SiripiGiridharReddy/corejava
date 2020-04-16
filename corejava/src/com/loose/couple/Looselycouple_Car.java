package com.loose.couple;

interface Travel {
	public void travel();
}

class Bike implements Travel {
	@Override
	public void travel() {
		System.out.println("Bike travel");
	}
}

public class Looselycouple_Car implements Travel {

	@Override
	public void travel() {
		System.out.println("car travel");
	}

	public static void main(String[] args) {
		Travel t = new Bike();
		Travel carloose = new Looselycouple_Car();
		carloose.travel();
		t.travel();
	}
}
