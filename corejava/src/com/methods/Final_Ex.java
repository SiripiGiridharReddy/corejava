package com.methods;
// we con't override final methods
// posible to inherite those methds
class Final_Ex1{
	final void method1(){System.out.println("Final_Ex1--method1");}
}
public class Final_Ex  extends Final_Ex1{

	final void method1(int j){System.out.println("method1");}
	final void method2(int i, int j){System.out.println("method2");}
	
	public static void main(String[] args) {
		Final_Ex1 Final_Ex1=new Final_Ex();
		Final_Ex1.method1();
		Final_Ex final_Ex=new Final_Ex();
		final_Ex.method1(10);
		final_Ex.method2(10,20);

	}
	
}
