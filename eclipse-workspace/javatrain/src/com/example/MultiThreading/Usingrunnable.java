package com.example.MultiThreading;
class Usingrunnable extends Thread{
	public void run() {
		System.out.println("Thread Running");
	}
	public static void main(String[] args) {
		Usingrunnable t= new Usingrunnable();
		Thread t1=new Thread(t);
		t1.start();
	}
}