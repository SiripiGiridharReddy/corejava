package com.multhread;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadSafe {

//	static int counter=0;
	public static void main(String[] args) {
		AtomicInteger counter=new AtomicInteger(0);

		Runnable thread= new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 10000; i++) {
//					counter++;
					counter.incrementAndGet();
				}

			}
		};
		Runnable thread1= new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 10000; i++) {
//					counter--;
					counter.decrementAndGet();
				}

			}
		};
		Thread increment= new Thread(thread);
		Thread decrement= new Thread(thread1);
		increment.start();
		decrement.start();
		try {
			increment.join();
			decrement.join();
		} catch (Exception e) {
		}
		System.out.println("Final count===="+counter);
	}


}
