package com.java8.functionalinterface;
interface Inter{

	int interest(int a, int b);
}

interface Calculator  {
	default void m1() {
		System.out.println("m1 method");
	}
	int add(int a, int b);
}

public class CalcFunctional implements Calculator {
	//************method 1 using normal class**************
	@Override
	public int add(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {
		Calculator c = new CalcFunctional();
		System.out.println(c.add(2, 3));

		//************method 2 using annonumus class**************
		Calculator c1=new Calculator() {

			@Override
			public int add(int a, int b) {
				// TODO Auto-generated method stub
				return a+b;
			}
		};
		System.out.println(c1.add(2, 1));
		//************method 3  using  lamda expression**************
		//		Calculator c2=(a,b)->{return a+b;};
		//		******{} and return statement is optional.
		Calculator c2=(a,b)-> a+b;
		System.out.println(c2.add(2	,1));
	}

}
//usefull linkes
//https://medium.com/swlh/functional-interfaces-and-lambda-expressions-java-8-series-part-1-4cc60f2542ba