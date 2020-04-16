package com.polymorphism;

public class MethodOverLoading {

	public void calculate(int i, int j) {
		System.out.println("calculate with 2param=" + i * j);
	}

	public int calculate(int i, int j, int k) {
		System.out.println("calculate with 3param=" +i + j);
		return i+j+k;
	}

	public static void main(String[] args) {
		MethodOverLoading methodOverLoading = new MethodOverLoading();
		methodOverLoading.calculate(2, 2);
		
		methodOverLoading.calculate(1, 2,3);
		
	}

}
