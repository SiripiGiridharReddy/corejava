package com.java8;

interface FunctionalIn {

	int calculation();
}

public class FunctionalInterfaceImpl implements FunctionalIn {

	@Override
	public int calculation() {
		System.out.println("calclu");
		return 0;
	}

	public static void main(String[] args) {

		FunctionalInterfaceImpl f=new FunctionalInterfaceImpl();
		f.calculation();
		
	}
}
