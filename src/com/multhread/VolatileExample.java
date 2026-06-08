package com.multhread;

public class VolatileExample extends Thread {
    private volatile boolean flag = false;

    public void run() {
    	int count=0;
        while (!flag) {
            // Do some work
        	System.out.println("Giri="+count++);
        }
        System.out.println("Thread has finished its execution.");
    }

    public static void main(String[] args) throws InterruptedException {
        VolatileExample thread = new VolatileExample();
        thread.start();

        // Allow some time for the thread to execute
        Thread.sleep(1000);

        // Set the flag to true, indicating the thread to finish its execution
        thread.flag = true;

        // Wait for the thread to complete
        thread.join();

        System.out.println("Main thread exiting.");
    }
}
