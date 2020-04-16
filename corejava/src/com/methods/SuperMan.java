package com.methods;

public class SuperMan  implements FlyInterface{
	
	public  void fly()
	{
		System.out.println("SuperMan default method example");
	}
	@Override
	public void landing() {
		System.out.println("SuperMan==landing");
		
	}
	@Override
		public void takoff() {
		System.out.println("SuperMan==takeoff");

			
		}

}
