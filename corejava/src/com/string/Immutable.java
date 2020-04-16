package com.string;

public class Immutable {
	public static void main(String[] args) {
		
		String s1 = new String("chennai");
		String s2 = new String("chennai");
		System.out.println(s1.intern()==s2.intern());
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		s1=s2.concat(s1);
		System.out.println(s1.hashCode());
		
		StringBuffer stringBuffer=new StringBuffer("giri");
		StringBuffer stringBuffer1=new StringBuffer("giri");
		System.out.println("buffe"+stringBuffer.hashCode());
		System.out.println(stringBuffer1.hashCode());
		
		stringBuffer.append(stringBuffer1);
		System.out.println(stringBuffer);
		
		System.out.println(stringBuffer.hashCode());

	}
}
