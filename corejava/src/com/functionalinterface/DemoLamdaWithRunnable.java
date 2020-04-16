package com.functionalinterface;

import java.text.DateFormat;
import java.time.LocalDateTime;
import java.util.Date;

public class DemoLamdaWithRunnable {
public static void main(String[] args) {
	
//	Using ()->{ printTime();}; static method reference with no return no args
	
	Runnable runnable= ()->{ printTime();};
	
	Thread thread=new Thread(runnable);
	thread.start();
	System.out.println(thread);
	
}

 static void printTime()
{
	
	 while(true)
	 {
		 /*Date date=new Date();
		 
		 DateFormat dateFormat=DateFormat.getTimeInstance();
		 String time=dateFormat.format(date);*/
		 
		 LocalDateTime time=LocalDateTime.now();
		 System.out.println(time);
		 try {
			 Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	 }
}
}
