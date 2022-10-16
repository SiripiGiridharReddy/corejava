package com.java8.functionalinterface;
 interface InterestCalculator {

//	functional interface Must have only one method
//	only one method is allowed inside functional interface indide
	double calculate(double principle,double rate,int duration);
	
//	String name();
	
}
 
public class DemoFunctionalInterface {

	private static double principle=1200;
	private static double rate=4.5;
	private static int duration=5;
	
	public static void main(String[] args) {
		// use anonymous classE

		print(new InterestCalculator() {
			
			@Override
			public double calculate(double principle, double rate, int duration) {
				return principle*rate/100/12*duration;
				
			}
		});
		
		//using lamda expressions
//		1.method arguments
//		-> and ret
		print((principle,rate,duration)->{return principle*rate/100/12*duration;});
		
	}

	private static void print(InterestCalculator interestCalculator) {
		
		double amount=interestCalculator.calculate(principle, rate, duration);
		System.out.println("amount is="+amount);
		
		
		
	}
}
