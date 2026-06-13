package com.example.MultiThreading;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Table table=new Table();
		Thread1 t1=new Thread1(table);
		Thread2 t2=new Thread2(table);
		t1.start();
		t2.start();
	}

}
