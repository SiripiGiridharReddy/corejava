package com.multhread;

class Test extends Thread {
	public void run()  {
		for (int i = 0; i < 50; i++) {
			
			try {
				Thread.sleep(500);
			} catch (Exception e) {
				// TODO: handle exception
			}
			System.out.println("1-50="+i);	
		}

	}
}
class Test1 extends Thread{
	public void run() {
		for (int i = 51; i < 100; i++) {
			try {
				Thread.sleep(500);
			} catch (Exception e) {
				// TODO: handle exception
			}
			System.out.println("51-100="+i);	
		}
		
	}
}
public class Multiple  {

	public static void main(String[] args) {

		long currentTimeMillis = System.currentTimeMillis();
		Test t=new Test();
		Test1 t1=new Test1();
		t.start();
		t1.start();
		t.run();
		t1.run();
//		System.out.println(Arrays.toString(values));

	}
}
