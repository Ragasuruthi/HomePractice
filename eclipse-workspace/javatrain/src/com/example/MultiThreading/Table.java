package com.example.MultiThreading;

public class Table {
	static synchronized void printTable(int n){
		for(int i=1;i<=n;i++) {
			System.out.println(i+"*"+n+"="+i*n);
		}
	}
}
