package com.suresh.practice;

public class Welcome {
	
	public void add(int x,int y)
	{
		System.out.println("adding value are:"+x+y);
	}
	
	public static void main(String[] args) {
		Welcome welcome=new Welcome();
		welcome.add(12, 23);
	}
}