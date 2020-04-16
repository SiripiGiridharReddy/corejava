package com.multithreas;
class MethodChaining extends Thread
{
	public void run()
	{
		m1();
		m2();
		m3();
		run(10);
		
		System.out.println(Thread.currentThread());
	}
	public void m1(){System.out.println("m1 thread");}
	public void m2(){System.out.println("m2 thread");}
	public void m3(){System.out.println("m3 thread");}
	public void run(int a)
	{
		System.out.println(a);
		System.out.println(Thread.currentThread());
	}
	
	}
public class Example5
{
	public static void main(String[] args)
	{
		MethodChaining c= new MethodChaining();
		c.start();
		System.out.println(Thread.currentThread());
		System.out.println("main");
	}

}
