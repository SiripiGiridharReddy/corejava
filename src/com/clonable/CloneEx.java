package com.clonable;

public class CloneEx implements Cloneable{

	int i;
	String s;
	public static void main(String[] args) throws CloneNotSupportedException {
		

		CloneEx ex=new CloneEx();
		ex.i=9;
		ex.s="giri";
		System.out.println(ex);
		CloneEx ex2=(CloneEx) ex.clone();
		ex2.i=99;
		System.out.println(ex2);
		
		
		
	}
	
	
	
	
	
	@Override
	public String toString() {
		return "CloneEx [i=" + i + ", s=" + s + "]";
	}
	
	
	
}
