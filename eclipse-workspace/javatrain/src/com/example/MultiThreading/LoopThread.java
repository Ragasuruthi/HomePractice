package com.example.MultiThreading;

class LoopThread extends Thread{
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.print(Thread.currentThread().getName()+" "+i);
		}
	}
	public static void main(String[] args) {
		LoopThread t11 = new LoopThread();
		LoopThread t21 = new LoopThread();

	    t11.setName("FirstThread\n");
	    t21.setName("SecondThread\n");

	    t11.start();
	    t21.start();
	}
}
