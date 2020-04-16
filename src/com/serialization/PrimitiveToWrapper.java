package com.serialization;

public class PrimitiveToWrapper
{
public static void main(String[] args)
{
	
	int i=133;
//	System.out.println(i.toString());
	System.out.println("convert primitive to Wrapper");
	Integer o=Integer.valueOf(111);
	System.out.println(o.toString());
	byte b=23;
	System.out.println(b);
	Byte b1=Byte.valueOf(b);
	System.out.println(b1.toString());
	System.out.println("==wrapper to primitiver====");
	
	int ii=o.intValue();
	System.out.println(ii);
	System.out.println("String to primitive");
	String s="123";
	int i2=Integer.parseInt(s);
	System.out.println(i2);
	
	
	int z=44;
	int y=33;
	Integer iii=Integer.valueOf(z);	
	Integer ii2i=Integer.valueOf(y);	
	System.out.println(iii.toString());
	System.out.println(ii2i.toString());
	
	System.out.println("wrapper to primitive");
	
	byte ba=iii.byteValue();
	System.out.println(ba);
	
	
}
}
