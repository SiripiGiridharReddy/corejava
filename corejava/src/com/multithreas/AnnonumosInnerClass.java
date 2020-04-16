package com.multithreas;
//Name less inner class
public class AnnonumosInnerClass
{
	public static void main(String[] args)
	{
		new Thread()
		{
			public void run()
			{
				System.out.println("first thread");
			}
		}.start();;
		
		new Thread()
		{
			public void run()
			{
				System.out.println("second thread");
			}
		}.start();;
 	}
	
}
