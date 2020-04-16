package com.inheritance;


class B{
	public void getMethod(){
		System.out.println("method of B class");
	}
}
class C extends B{
	public void getMethod(){
		System.out.println("method of C class");
	}
}

public class A extends B  implements InterfaceA{
	public void getMethod(){
		System.out.println("method of A class");
	}
	public static void main(String[] args) {
		A a=new A();
		
		a.getMethod();
		C c=new C();
		c.getMethod();
		}
	@Override
	public void IB() {
		// TODO Auto-generated method stub
		
	}
}
