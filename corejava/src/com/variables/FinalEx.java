package com.variables;
class  final1{
//	final variable we cn't override and extend also
	public final int x=0;
	public  void method(){
		System.out.println("final1--method");
	}
}
public class FinalEx extends final1 {
	public final void method(){
		System.out.println("FinalEx--method");
	}
	public final int methodq(){
		System.out.println("FinalEx--method2");
		return 1;
	}
	public static void main(String[] args) {
		FinalEx fx=new FinalEx();
		int i=fx.methodq();
		System.out.println(i);
		final1 p=new FinalEx();
		p.method();
		
		
		
	}
}
