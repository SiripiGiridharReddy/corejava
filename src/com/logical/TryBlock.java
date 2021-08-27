package com.logical;

public class TryBlock {
	public static void main(String[] args) {
		try {
			System.out.println(10 / 5);
			System.exit(0);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("finally block");
		}
	}
}
