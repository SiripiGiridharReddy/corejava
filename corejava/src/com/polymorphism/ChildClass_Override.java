package com.polymorphism;

class Parent {
	int i=2;
	int j=3;
	protected void calculate(int i, int j) {
		System.out.println("Addition=" + i + j);
	}
}

public class ChildClass_Override extends Parent {

	protected void calculate(int i, int j) {
		System.out.println("multiplication="+ i*j);
	}

	public static void main(String[] args) {
		Parent p = new ChildClass_Override();
		p.calculate(2,3);
	}
}
