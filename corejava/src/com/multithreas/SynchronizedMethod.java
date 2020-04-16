package com.multithreas;
class Syn
{
	public synchronized void check(String s)
	{
		for (int i = 0; i < 2; i++)
		{
			
			System.out.println(s);
		}
	}
}
class Th1 extends Thread
{
	Syn s=new Syn();
public void run()
{
	s.check("giri");
}	
}
class Th2 extends Thread
{
	Syn s=new Syn();
	public void run()
	{
		s.check("from");
	}	
}
class Th3 extends Thread
{
	Syn s=new Syn();
	public void run()
	{
		s.check("tpt");
	}	
}
public class SynchronizedMethod
{
public static void main(String[] args)
{
	Th1 t=new Th1();
	Th2 t2=new Th2();
	Th3 t3=new Th3();
	t.start();
	t2.start();
	t3.start();
}	
}