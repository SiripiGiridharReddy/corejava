package com.methods;

public class Main {
public static void main(String[] args) {
	
	FlyInterface fly=new FlyImpl();
	FlyInterface fly1=new SuperMan();
	
	FlyInterface.throwThem(fly,fly1);
	
}
}
