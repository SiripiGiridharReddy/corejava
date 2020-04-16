
package com.methods;
public interface FlyInterface {

	default void fly()
	{
		System.out.println("default method example");
	}

	void landing();//normol method
	void takoff();

	
	static void throwThem(FlyInterface... flyInterfaces )
	{
		for (FlyInterface flyInterface : flyInterfaces) {
			
			flyInterface.fly();
		}
	}

	static void throwThem(FlyInterface fly, FlyInterface fly1) {
		// TODO Auto-generated method stub
		
	}
	
}
