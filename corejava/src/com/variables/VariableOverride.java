package com.variables;
class Variab
{
static int b=30;

}

public class VariableOverride
{
	
	static int a = 100;

	public static void main(String[] args)
	{
		VariableOverride o = new VariableOverride();
		o.a = 200;
		System.out.println(VariableOverride.a);
		Variab b1=new Variab();
		System.out.println(b1.b=23);
//		System.out.println(Variab.b);;
	}
}
