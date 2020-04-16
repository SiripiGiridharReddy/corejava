package com.logical;

public class SpecialCharToSplit {
	public static void main(String[] args) {

		
		String s="giri@reddy$chenn@smp";
//		need to maintain [\\s-----]
		String regex="[\\s!@#$%^&]";
		
		String[] str=s.split(regex);
		for(String s1:str)
		{
			System.out.println(s1.toString());
		}
			
		
		
	}
}
