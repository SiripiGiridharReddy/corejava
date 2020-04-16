package com.loose.couple;

class Titely_vehical {
	public void getStartCarMethod() {
		System.out.println("calling Car started");
	}

	public String getCarRunning() {
		return "car running";
	}
}

public class TitelyCar {
	public static void main(String[] args) {
		Titely_vehical ca = new Titely_vehical();
		ca.getStartCarMethod();
		String return1 = ca.getCarRunning();
		System.out.println(return1);
	}

}
