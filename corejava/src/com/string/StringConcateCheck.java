package com.string;

public class StringConcateCheck
{
public static void main(String[] args)
{
	String s1="giri";
	s1.concat("reddy");
	System.out.println(s1);
	StringBuffer b=new StringBuffer("giri");
	b.append("reddy");
	System.out.println(b);
}
}
